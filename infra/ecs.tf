# Cluster ECS lógico
resource "aws_ecs_cluster" "projeto_cluster" {
  name = "projeto-cartao-cluster-v2"
}

# Grupo de Logs para você acompanhar os prints do Kotlin pelo CloudWatch
resource "aws_cloudwatch_log_group" "ecs_logs" {
  name              = "/ecs/cardsMockGenerator"
  retention_in_days = 3
}

# Definição do comportamento do container (CPU, Memória e Permissões)
resource "aws_ecs_task_definition" "app_task" {
  family                   = "cardsMockGenerator-task"
  network_mode             = "awsvpc"
  requires_compatibilities = ["FARGATE"]
  cpu                      = "256" # 0.25 vCPU
  memory                   = "512" # 512 MB RAM

  execution_role_arn       = aws_iam_role.ecs_execution_role.arn
  task_role_arn            = aws_iam_role.ecs_task_role.arn

  container_definitions = jsonencode([{
    name      = "cardsMockGenerator-container"
    image     = var.app_image
    essential = true

    environment = [
      {
        name  = "AWS_SQS_QUEUE_URL"
        value = aws_sqs_queue.pedidos_queue.url
      },
      {
        name  = "AWS_REGION"
        value = var.aws_region
      }
    ]

    logConfiguration = {
      logDriver = "awslogs"

      options = {
        "awslogs-group"         = aws_cloudwatch_log_group.ecs_logs.name
        "awslogs-region"        = var.aws_region
        "awslogs-stream-prefix" = "ecs"
      }
    }
  }])
}

# O Serviço que mantém a instância Fargate rodando
resource "aws_ecs_service" "app_service" {
  name            = "cardsMockGenerator-service"
  cluster         = aws_ecs_cluster.projeto_cluster.id
  task_definition = aws_ecs_task_definition.app_task.arn
  desired_count   = 1
  launch_type     = "FARGATE"

  network_configuration {

    subnets = data.aws_subnets.default.ids

    security_groups = [
      aws_security_group.ecs_sg.id
    ]

    assign_public_ip = true
  }
}

# aws ecr get-login-password --region us-east-1 | docker login jaycesar-dev AWS --password-stdin 197476564977.dkr.ecr.us-east-1.amazonaws.com
#
# docker build -t <mockGenerator> .

# docker tag mockGenerator:latest 197476564977.dkr.ecr.us-east-1.amazonaws.com/mockGenerator:latest