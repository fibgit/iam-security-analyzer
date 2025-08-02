package com.cloudsecurity;

import software.amazon.awssdk.services.iam.IamClient;
import software.amazon.awssdk.regions.Region;

public class IAMSecurityAnalyzer {


    private final IamClient iamClient;

    public IAMSecurityAnalyzer(){
        this.iamClient = IamClient.builder()
                .region(Region.of(Config.getAwsRegion()))
                .build();
    }

    public void listAllRoles(){
        System.out.println("Listing all IAM roles...");

        try {

            var allRoles = iamClient.listRolesPaginator();

            for( var page : allRoles ){
                for( var role : page.roles() ){
                    System.out.println("Role: " + role.roleName());
                }
            }

        } catch (Exception e) {
            System.err.println("Error listing roles: " + e.getMessage());
        }
    }

    public void analyzeIANSecurity(){
        System.out.println("=== IAM Security Analysis ===");
        listAllRoles();
    }

    public static void main(String[] args) {
        System.out.println("Starting IAM Security Analysis");
        IAMSecurityAnalyzer analyzer = new IAMSecurityAnalyzer();
         analyzer.analyzeIANSecurity();
    }

}