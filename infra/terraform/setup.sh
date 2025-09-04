#!/usr/bin/env bash


sudo su

apt-get update -y

apt-get upgrade -y

apt-get install docker.io docker-compose git -y

systemctl start docker

usermod -aG docker ubuntu