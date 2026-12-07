<img width="1607" height="647" alt="image" src="https://github.com/user-attachments/assets/370df8c6-b323-4120-bbb5-3a1e97de3f1b" />


<img width="1881" height="945" alt="image" src="https://github.com/user-attachments/assets/a7db8112-f96b-4b52-9138-d46bdd88a7f0" />


<img width="1122" height="677" alt="image" src="https://github.com/user-attachments/assets/3d9a0b96-796b-4c4d-a2cd-92358e9dbd59" />


##Need to Install :
 - argocd
 - argo-rollouts
 - local-path storage if not gp3.
 - ingress-nginx
 - add www.ankusys.com NodeIP  to local/host file.

##Main commands:
- kubectl get all -n emp-prod
- kubectl get sc
- kubectl get all -n ingress-nginx
- kubectl argo rollouts get rollout app-deployment
- helm get -A
- 
