<b>WELCOME TO EMPLOYEE TRACKING CI-CD PIPELINE</b> 
<br/><br/><br/>


<img width="1607" height="647" alt="image" src="https://github.com/user-attachments/assets/370df8c6-b323-4120-bbb5-3a1e97de3f1b" />
<br/><br/>

<img width="1881" height="945" alt="image" src="https://github.com/user-attachments/assets/a7db8112-f96b-4b52-9138-d46bdd88a7f0" />
<br/><br/>

<img width="1122" height="677" alt="image" src="https://github.com/user-attachments/assets/3d9a0b96-796b-4c4d-a2cd-92358e9dbd59" />
<br/><br/>

<img width="1072" height="486" alt="image" src="https://github.com/user-attachments/assets/fa2a5fbd-c4a6-43ae-b4a6-0da60eda54f9" />

<br/><br/>

<img width="1092" height="592" alt="image" src="https://github.com/user-attachments/assets/289c4186-b3f7-4b8a-816f-e1e2b9c61038" />
<br/> 
<img width="896" height="477" alt="image" src="https://github.com/user-attachments/assets/f50caea9-3716-4fec-9e9f-fd51cc02cb19" />


<br/><br/>

USE jenkins piepline for CI part as well. 
<br/><br/>
<img width="1442" height="466" alt="image" src="https://github.com/user-attachments/assets/6ac3305f-0421-440f-b441-bbb56d5c32ac" /> <br/><br/>



<br/><br/>

GitHub Actions: 
<br/><br/>

<img width="1882" height="612" alt="image" src="https://github.com/user-attachments/assets/c0907106-d7a3-4001-9917-951d8490d1b4" /> <br/><br/>
<img width="1432" height="332" alt="image" src="https://github.com/user-attachments/assets/8764d783-6d72-4f15-9a89-d304c1911572" />
 <br/><br/>
<br/><br/>


**##Need to Install :**
 - argocd
 - argo-rollouts
 - local-path storage if not gp3.
 - ingress-nginx
 - add www.ankusys.com NodeIP  to local/host file.
 - metrics Server

**##Main commands:**
- kubectl get all -n emp-prod
- kubectl get sc
- kubectl get all -n ingress-nginx
- kubectl argo rollouts get rollout app-deployment
- helm get -A

**#JenkinsCI:**
- jdk21 required.
- Github cred with access token
- docker credentials.
- maven, jdk - tools
- Add Jenkins as users in docker group.
- make sure the Github username changed in pipeline

**##Trivy Scan:** 
- Download Docker :
    sudo apt install docker.io
  
- Download trivy scan on Jenkins server :
    # Download and install Trivy
      curl -sfL https://raw.githubusercontent.com/aquasecurity/trivy/main/contrib/install.sh | sudo sh -s -- -b /usr/local/bin
    # Verify installation
      trivy --version
 
 - Run this on jenkins server to setup tmp directory:
   
    mkdir -p /var/lib/jenkins/trivy-tmp <br/>
    chown jenkins:jenkins /var/lib/jenkins/trivy-tmp <br/>
    cd /var/lib/jenkins <br/>
    sudo -u jenkins env TMPDIR=/var/lib/jenkins/trivy-tmp trivy image --download-db-only <br/>
    sudo -u jenkins env TMPDIR=/var/lib/jenkins/trivy-tmp trivy image --download-java-db-only <br/>
    <br/>
    ls -lh /var/lib/jenkins/.cache/trivy/db /var/lib/jenkins/.cache/trivy/java-db <br/>

  **#Install Metrics Server**
   ## Metrics Server Installation

     Metrics Server provides the CPU and memory metrics that the Horizontal Pod Autoscaler (HPA) needs.
     
     ### Prerequisites
     - A running Kubernetes cluster (kubeadm)
     - `kubectl` access to the cluster
     
     ### Install
     
     ```bash
     # 1. Deploy Metrics Server
     kubectl apply -f https://github.com/kubernetes-sigs/metrics-server/releases/latest/download/components.yaml
     
     # 2. Allow kubeadm self-signed kubelet certificates
     kubectl patch deployment metrics-server -n kube-system --type=json \
       -p='[{"op":"add","path":"/spec/template/spec/containers/0/args/-","value":"--kubelet-insecure-tls"}]'
     
     # 3. Wait until it is ready
     kubectl rollout status deployment/metrics-server -n kube-system
     ```
     
     ### Verify
     
     ```bash
     kubectl top nodes
     kubectl top pods -n emp-prod
     kubectl get hpa -n emp-prod

     
##We have created two services one is for stable app and other one is for canary-deployment service. Whenever we deploy new image version that time canary-service will create new vesrions  with their pod and then replaced with stable version.
