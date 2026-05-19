variable "aws_region" {
  type    = string
  default = "us-east-1"
}

variable "queue_name" {
  type    = string
  default = "solicitacoes-cartao-queue"
}

variable "app_image" {
  type    = string
  default = "197476564977.dkr.ecr.us-east-1.amazonaws.com/cardsmockgeneratorv2:latest"
}

variable "subnets" {
  type    = list(string)
  default = ["subnet-xxxxxx", "subnet-yyyyyy"] # ⚠️ Substitua pelas suas subnets da VPC padrão
}

# aws ecs update-service --cluster projeto-cartao-cluster --service mockgenerator-service --force-new-deployment