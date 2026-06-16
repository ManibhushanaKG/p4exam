pipeline{
	agent any
	tools{
		maven 'Maven'
	}
	stages{
		stage('Checkout'){
			steps{
				git branch:'master', url:'https://github.com/ManibhushanaKG/p4exam'
			}
		}
		stage('Build'){
			steps{
				sh 'mvn clean install'
			}
		}
		stage('Run Application'){
			steps{
				sh 'mvn exec:java -Dexec.mainClass="com.example.App"'
			}
		}
	}
	post{
		success{
			echo 'Build successfull'
		}
		failure{
			echo 'Build failed'
		}
	}
}
