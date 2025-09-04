terraform {
  required_providers {
    aws = {
      source  = "hashicorp/aws"
      version = "5.81.0"
    }
  }
}
data "aws_vpc" "default" {
  default = true
}

data "aws_subnets" "default" {
  filter {
    name   = "vpc-id"
    values = [data.aws_vpc.default.id]
  }
}


resource "aws_security_group" "sec_group_http" {
  name        = "allow_http"
  description = "Permitir HTTP e SSH"
  vpc_id      = data.aws_vpc.default.id

  ingress {
    from_port   = 80
    to_port     = 80
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  ingress {
    from_port = 22
    to_port   = 22
    protocol  = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }


  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = { Name = "allow_http" }
}

resource "aws_security_group" "sec_group_https" {
  name        = "allow_https"
  description = "Permitir HTTPS"
  vpc_id      = data.aws_vpc.default.id

  ingress {
    from_port   = 443
    to_port     = 443
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }


  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = { Name = "allow_https" }
}

resource "aws_security_group" "sec_group_db" {
  name        = "allow_pgsql"
  description = "Permitir PostgreSQL"
  vpc_id      = data.aws_vpc.default.id

  ingress {
    from_port       = 5432
    to_port         = 5432
    protocol        = "tcp"
    security_groups = [aws_security_group.sec_group_http.id]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = { Name = "allow_postgres" }
}

resource "aws_db_subnet_group" "default" {
  name       = "rds-subnet-group"
  subnet_ids = data.aws_subnets.default.ids

  tags = { Name = "rds-subnet-group" }
}

resource "aws_db_instance" "postgres" {
  identifier             = "java-crud-postgres"
  engine                 = "postgres"
  engine_version         = "17.4"
  instance_class         = "db.t3.micro"
  allocated_storage      = 20
  db_name                = var.db_name
  username               = var.db_username
  password               = var.db_password
  port                   = var.db_port
  publicly_accessible    = true
  vpc_security_group_ids = [aws_security_group.sec_group_db.id]
  db_subnet_group_name   = aws_db_subnet_group.default.name
  skip_final_snapshot    = true

  tags = { Name = "java-crud-rds" }
}

resource "aws_instance" "servidor_web" {
  ami                    = "ami-0bbdd8c17ed981ef9"
  instance_type          = "t3.micro"
  user_data              = file("setup.sh")
  vpc_security_group_ids = [aws_security_group.sec_group_http.id, aws_security_group.sec_group_https.id]
  key_name = "java-crud-key"
  tags = {"Name" = "servidor-web"}

}
