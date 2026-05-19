resource "aws_sqs_queue" "pedidos_queue" {
  name                      = var.queue_name
  delay_seconds             = 0
  max_message_size          = 262144 # 256 KB
  message_retention_seconds = 86400  # 1 dia
  receive_wait_time_seconds = 10     # Long polling para economia de requisições

  tags = {
    Environment = "Desenvolvimento"
    Project     = "CardsMockGenerator"
  }
}