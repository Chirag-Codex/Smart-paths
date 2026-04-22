package com.example.smartpaths.config;

import com.example.smartpaths.entity.*;
import com.example.smartpaths.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@Order(3)
@RequiredArgsConstructor
public class ResourceDataLoader implements CommandLineRunner {

    private final ResourceRepository resourceRepository;
    private final DomainRepository domainRepository;

    @Override
    public void run(String... args) throws Exception {
        if (resourceRepository.count() == 0) {
            System.out.println("Loading resource data...");

            Domain pythonDomain = domainRepository.findByName("Python Programming").orElse(null);
            Domain dataScienceDomain = domainRepository.findByName("Data Science").orElse(null);
            Domain cloudDomain = domainRepository.findByName("Cloud Computing").orElse(null);
            Domain cybersecurityDomain = domainRepository.findByName("Cybersecurity").orElse(null);
            Domain webDevDomain = domainRepository.findByName("Web Development").orElse(null);

            if (pythonDomain != null) {
                loadPythonResources(pythonDomain);
            }
            if (dataScienceDomain != null) {
                loadDataScienceResources(dataScienceDomain);
            }
            if (cloudDomain != null) {
                loadCloudResources(cloudDomain);
            }
            if (cybersecurityDomain != null) {
                loadCybersecurityResources(cybersecurityDomain);
            }
            if (webDevDomain != null) {
                loadWebDevResources(webDevDomain);
            }

            System.out.println("✅ Loaded " + resourceRepository.count() + " resources successfully!");
        } else {
            System.out.println("Resources already exist. Skipping load. (Total: " + resourceRepository.count() + ")");
        }
    }

    private void loadPythonResources(Domain domain) {
        List<Resource> resources = Arrays.asList(
                createResource(
                        "Complete Python Bootcamp",
                        "https://www.udemy.com/course/complete-python-bootcamp/",
                        ResourceType.COURSE,
                        "Udemy",
                        false,
                        2400,
                        "Learn Python from scratch to advanced concepts with hands-on projects including web development, data analysis, and automation",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Python Official Documentation",
                        "https://docs.python.org/3/",
                        ResourceType.DOCUMENTATION,
                        "Python.org",
                        true,
                        null,
                        "Official Python documentation covering all language features, standard library, and tutorials",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Automate the Boring Stuff with Python",
                        "https://automatetheboringstuff.com/",
                        ResourceType.BOOK,
                        "No Starch Press",
                        true,
                        null,
                        "Practical programming for total beginners. Learn Python by automating everyday tasks",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "CS50's Introduction to Computer Science",
                        "https://www.edx.org/course/cs50s-introduction-to-computer-science",
                        ResourceType.COURSE,
                        "edX",
                        true,
                        720,
                        "Harvard's free CS course covering Python, algorithms, and data structures",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Real Python Tutorials",
                        "https://realpython.com/",
                        ResourceType.BLOG,
                        "Real Python",
                        true,
                        null,
                        "High-quality Python tutorials, articles, and guides for all skill levels",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "Python Crash Course",
                        "https://nostarch.com/pythoncrashcourse2e",
                        ResourceType.BOOK,
                        "No Starch Press",
                        false,
                        null,
                        "A hands-on, project-based introduction to Python programming",
                        "BEGINNER",
                        domain
                )
        );
        resourceRepository.saveAll(resources);
    }

    private void loadDataScienceResources(Domain domain) {
        List<Resource> resources = Arrays.asList(
                createResource(
                        "Data Science Professional Certificate",
                        "https://www.coursera.org/professional-certificates/ibm-data-science",
                        ResourceType.COURSE,
                        "Coursera",
                        false,
                        4800,
                        "Complete data science certification from IBM covering Python, SQL, ML, and data visualization",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "Kaggle Learn - Data Science",
                        "https://www.kaggle.com/learn",
                        ResourceType.COURSE,
                        "Kaggle",
                        true,
                        null,
                        "Free micro-courses on Python, ML, SQL, and data visualization",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Pandas Documentation",
                        "https://pandas.pydata.org/docs/",
                        ResourceType.DOCUMENTATION,
                        "Pandas",
                        true,
                        null,
                        "Official documentation for Pandas - the essential data manipulation library",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "Scikit-learn Documentation",
                        "https://scikit-learn.org/stable/documentation.html",
                        ResourceType.DOCUMENTATION,
                        "Scikit-learn",
                        true,
                        null,
                        "Complete guide to machine learning with Python",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "Python for Data Analysis",
                        "https://www.oreilly.com/library/view/python-for-data/9781491957653/",
                        ResourceType.BOOK,
                        "O'Reilly",
                        false,
                        null,
                        "Data manipulation with Pandas, NumPy, and IPython",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "StatQuest with Josh Starmer",
                        "https://www.youtube.com/@statquest",
                        ResourceType.YOUTUBE,
                        "YouTube",
                        true,
                        null,
                        "Excellent statistics and machine learning explanations",
                        "BEGINNER",
                        domain
                )
        );
        resourceRepository.saveAll(resources);
    }

    private void loadCloudResources(Domain domain) {
        List<Resource> resources = Arrays.asList(
                createResource(
                        "AWS Cloud Practitioner Certification",
                        "https://www.aws.training/",
                        ResourceType.COURSE,
                        "AWS Training",
                        true,
                        480,
                        "Official AWS training for Cloud Practitioner certification",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Docker Documentation",
                        "https://docs.docker.com/",
                        ResourceType.DOCUMENTATION,
                        "Docker",
                        true,
                        null,
                        "Official Docker documentation and tutorials",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Kubernetes Tutorial",
                        "https://kubernetes.io/docs/tutorials/",
                        ResourceType.DOCUMENTATION,
                        "Kubernetes",
                        true,
                        null,
                        "Official Kubernetes tutorials for beginners",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "Terraform Tutorials",
                        "https://learn.hashicorp.com/terraform",
                        ResourceType.COURSE,
                        "HashiCorp",
                        true,
                        360,
                        "Infrastructure as Code with Terraform",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "Google Cloud Training",
                        "https://cloud.google.com/training",
                        ResourceType.COURSE,
                        "Google Cloud",
                        true,
                        null,
                        "Free Google Cloud training and certification prep",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Azure Fundamentals AZ-900",
                        "https://learn.microsoft.com/en-us/training/azure/",
                        ResourceType.COURSE,
                        "Microsoft Learn",
                        true,
                        480,
                        "Microsoft's official Azure Fundamentals course",
                        "BEGINNER",
                        domain
                )
        );
        resourceRepository.saveAll(resources);
    }

    private void loadCybersecurityResources(Domain domain) {
        List<Resource> resources = Arrays.asList(
                createResource(
                        "TryHackMe",
                        "https://tryhackme.com/",
                        ResourceType.COURSE,
                        "TryHackMe",
                        true,
                        null,
                        "Hands-on cybersecurity training with interactive labs",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Hack The Box",
                        "https://www.hackthebox.com/",
                        ResourceType.COURSE,
                        "Hack The Box",
                        false,
                        null,
                        "Advanced CTF challenges and penetration testing labs",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "OWASP Top 10",
                        "https://owasp.org/www-project-top-ten/",
                        ResourceType.DOCUMENTATION,
                        "OWASP",
                        true,
                        null,
                        "The most critical web application security risks",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "Network Security Fundamentals",
                        "https://www.youtube.com/watch?v=9G9Ix7u-UQE",
                        ResourceType.YOUTUBE,
                        "YouTube",
                        true,
                        180,
                        "Complete network security course for beginners",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "CompTIA Security+ Study Guide",
                        "https://www.comptia.org/certifications/security",
                        ResourceType.BOOK,
                        "CompTIA",
                        false,
                        null,
                        "Official CompTIA Security+ certification study guide",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "The Web Application Hacker's Handbook",
                        "https://www.wiley.com/en-us/The+Web+Application+Hacker%27s+Handbook%2C+2nd+Edition-p-9781118026472",
                        ResourceType.BOOK,
                        "Wiley",
                        false,
                        null,
                        "Comprehensive guide to web application security testing",
                        "ADVANCED",
                        domain
                )
        );
        resourceRepository.saveAll(resources);
    }

    private void loadWebDevResources(Domain domain) {
        List<Resource> resources = Arrays.asList(
                createResource(
                        "MDN Web Docs",
                        "https://developer.mozilla.org/",
                        ResourceType.DOCUMENTATION,
                        "Mozilla",
                        true,
                        null,
                        "The best resource for HTML, CSS, and JavaScript documentation",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "freeCodeCamp",
                        "https://www.freecodecamp.org/",
                        ResourceType.COURSE,
                        "freeCodeCamp",
                        true,
                        null,
                        "Full-stack web development curriculum with projects",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "The Odin Project",
                        "https://www.theodinproject.com/",
                        ResourceType.COURSE,
                        "The Odin Project",
                        true,
                        null,
                        "Complete full-stack JavaScript curriculum",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "React Documentation",
                        "https://react.dev/",
                        ResourceType.DOCUMENTATION,
                        "React",
                        true,
                        null,
                        "Official React documentation with interactive examples",
                        "INTERMEDIATE",
                        domain
                ),
                createResource(
                        "JavaScript.info",
                        "https://javascript.info/",
                        ResourceType.BLOG,
                        "JavaScript.info",
                        true,
                        null,
                        "Modern JavaScript tutorial from basics to advanced",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "CSS Tricks",
                        "https://css-tricks.com/",
                        ResourceType.BLOG,
                        "CSS-Tricks",
                        true,
                        null,
                        "CSS guides, tips, and tricks",
                        "BEGINNER",
                        domain
                ),
                createResource(
                        "Frontend Mentor",
                        "https://www.frontendmentor.io/",
                        ResourceType.COURSE,
                        "Frontend Mentor",
                        true,
                        null,
                        "Real-world frontend challenges with designs",
                        "INTERMEDIATE",
                        domain
                )
        );
        resourceRepository.saveAll(resources);
    }

    private Resource createResource(String title, String url, ResourceType type, String platform,
                                    Boolean isFree, Integer duration, String description,
                                    String difficulty, Domain domain) {
        return Resource.builder()
                .title(title)
                .url(url)
                .type(type)
                .platform(platform)
                .isFree(isFree)
                .duration(duration)
                .description(description)
                .difficulty(difficulty)
                .domain(domain)
                .rating(0)
                .totalRatings(0)
                .build();
    }
}