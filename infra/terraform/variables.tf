variable "db_name" {
  type        = string
  description = "Database name"
  default     = "devops"
}

variable "db_username" {
  type        = string
  description = "Database username"
}

variable "db_password" {
  type        = string
  description = "Database password"
  sensitive   = true
}

variable "db_port" {
  type        = number
  default     = 5432
}
