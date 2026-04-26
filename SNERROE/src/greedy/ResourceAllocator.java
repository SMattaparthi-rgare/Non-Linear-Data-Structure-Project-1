package greedy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import models.Resource;

public class ResourceAllocator {

    private List<Resource> resources;

    /*
     * Constructor
     */
    public ResourceAllocator() {
        resources = new ArrayList<>();
    }

    /*
     * Add Resource
     */
    public void addResource(Resource resource) {
        resources.add(resource);
    }

    /*
     * Greedy Allocation Logic
     * Highest quantity resources are prioritized first
     */
    public void allocateResources() {

        Collections.sort(resources, new Comparator<Resource>() {
            @Override
            public int compare(Resource r1, Resource r2) {
                return r2.getQuantity() - r1.getQuantity();
            }
        });

        System.out.println("=== Greedy Resource Allocation ===");

        for (Resource resource : resources) {
            System.out.println(
                "Allocating: " +
                resource.getResourceName() +
                " | Quantity: " +
                resource.getQuantity()
            );
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        addResource(new Resource(1, "Oxygen Cylinders", 200));
        addResource(new Resource(2, "Food Packets", 500));
        addResource(new Resource(3, "Blood Units", 120));
        addResource(new Resource(4, "Emergency Kits", 300));

        allocateResources();
    }
}