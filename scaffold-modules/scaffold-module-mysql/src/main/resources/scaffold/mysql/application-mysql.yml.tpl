spring:
  config:
    activate:
      on-profile: mysql

app:
  adapters:
    mysql:
      mode: real
      url: ${MYSQL_JDBC_URL}
      username: ${MYSQL_USERNAME}
      password: ${MYSQL_PASSWORD}
