output "sqs_queue_url" {
  value       = aws_sqs_queue.pedidos_queue.url
  description = "A URL da fila SQS gerada pelo Terraform"
}