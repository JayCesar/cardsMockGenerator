# Execution Role: Permite ao ECS baixar a imagem do ECR e criar os logs no CloudWatch
resource "aws_iam_role" "ecs_execution_role" {
  name = "mockgenerator-execution-role"

  assume_role_policy = jsonencode({
    Version = "2012-10-17"
    Statement = [{
      Action    = "sts:AssumeRole"
      Effect    = "Allow"
      Principal = { Service = "ecs-tasks.amazonaws.com" }
    }]
  })
}

resource "aws_iam_role_policy_attachment" "ecs_execution_attachment" {
  role       = aws_iam_role.ecs_execution_role.name
  policy_arn = "arn:aws:iam::aws:policy/service-role/AmazonECSTaskExecutionRolePolicy"
}

# Task Role: Dá as permissões específicas do que o seu código Kotlin pode fazer na AWS
resource "aws_iam_role" "ecs_task_role" {
  name = "mockgenerator-task-role"

  assume_role_policy = jsonencode({
    Version = "2012-10-17"
    Statement = [{
      Action    = "sts:AssumeRole"
      Effect    = "Allow"
      Principal = { Service = "ecs-tasks.amazonaws.com" }
    }]
  })
}

# Política customizada para interagir exclusivamente com a fila criada no sqs.tf
resource "aws_iam_policy" "sqs_access_policy" {
  name        = "mockgenerator-sqs-access"
  description = "Permite enviar mensagens e buscar URL da fila especifica"

  policy = jsonencode({
    Version = "2012-10-17"
    Statement = [
      {
        Effect = "Allow"
        Action = [
          "sqs:SendMessage",
          "sqs:GetQueueUrl"
        ]
        Resource = aws_sqs_queue.pedidos_queue.arn
      }
    ]
  })
}

resource "aws_iam_role_policy_attachment" "ecs_task_sqs_attachment" {
  role       = aws_iam_role.ecs_task_role.name
  policy_arn = aws_iam_policy.sqs_access_policy.arn
}

resource "aws_security_group" "ecs_sg" {

  name = "mockgenerator-sg"

  vpc_id = data.aws_vpc.default.id

  egress {

    from_port   = 0
    to_port     = 0
    protocol    = "-1"

    cidr_blocks = ["0.0.0.0/0"]
  }
}

