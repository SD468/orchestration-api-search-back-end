package com.userapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.*;

@Entity
@Table(name = "users", indexes = {
    @Index(name = "idx_user_email", columnList = "email"),
    @Index(name = "idx_user_username", columnList = "username"),
    @Index(name = "idx_user_role", columnList = "role")
})
@Indexed
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @FullTextField(analyzer = "standard")
    @NotBlank(message = "First name is required")
    @Size(max = 50)
    @Column(name = "first_name")
    private String firstName;
    @KeywordField(name = "firstName_sort", sortable = org.hibernate.search.engine.backend.types.Sortable.YES, normalizer = "lowercase")
    @Column(name = "first_name_sort")
    private String firstNameSort;
    @FullTextField(analyzer = "standard")
    @NotBlank(message = "Last name is required")
    @Size(max = 50)
    @Column(name = "last_name")
    private String lastName;
    @KeywordField(name = "lastName_sort", sortable = org.hibernate.search.engine.backend.types.Sortable.YES, normalizer = "lowercase")
    @Column(name = "last_name_sort")
    private String lastNameSort;
    @Size(max = 50)
    @Column(name = "maiden_name")
    private String maidenName;
    @Min(value = 18, message = "Age must be at least 18")
    @Max(value = 120, message = "Age must be less than 120")
    private Integer age;
    @Pattern(regexp = "^(male|female|other)$", message = "Gender must be male, female, or other")
    private String gender;
    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    @Size(max = 100)
    private String email;
    @Size(max = 20)
    private String phone;
    @Size(max = 50)
    private String username;
    @Size(max = 100)
    private String password;
    @Column(name = "birth_date")
    private String birthDate;
    @Size(max = 500)
    private String image;
    @Size(max = 10)
    @Column(name = "blood_group")
    private String bloodGroup;
    private Double height;
    private Double weight;
    @Size(max = 20)
    @Column(name = "eye_color")
    private String eyeColor;
    @FullTextField(analyzer = "standard")
    @Size(max = 15)
    private String ssn;
    @Size(max = 50)
    private String ip;
    @Size(max = 50)
    @Column(name = "mac_address")
    private String macAddress;
    @Size(max = 200)
    private String university;
    @Size(max = 20)
    private String ein;
    @Size(max = 500)
    @Column(name = "user_agent")
    private String userAgent;
    @Pattern(regexp = "^(admin|moderator|user)$", message = "Role must be admin, moderator, or user")
    private String role;
    @Embedded
    private Address address;
    @Embedded
    private Hair hair;
    @Embedded
    private Bank bank;
    @Embedded
    private Company company;
    @Embedded
    private Crypto crypto;
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getFirstNameSort() { return firstNameSort; }
    public void setFirstNameSort(String firstNameSort) { this.firstNameSort = firstNameSort; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getLastNameSort() { return lastNameSort; }
    public void setLastNameSort(String lastNameSort) { this.lastNameSort = lastNameSort; }
    public String getMaidenName() { return maidenName; }
    public void setMaidenName(String maidenName) { this.maidenName = maidenName; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public Double getHeight() { return height; }
    public void setHeight(Double height) { this.height = height; }
    public Double getWeight() { return weight; }
    public void setWeight(Double weight) { this.weight = weight; }
    public String getEyeColor() { return eyeColor; }
    public void setEyeColor(String eyeColor) { this.eyeColor = eyeColor; }
    public String getSsn() { return ssn; }
    public void setSsn(String ssn) { this.ssn = ssn; }
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
    public String getMacAddress() { return macAddress; }
    public void setMacAddress(String macAddress) { this.macAddress = macAddress; }
    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }
    public String getEin() { return ein; }
    public void setEin(String ein) { this.ein = ein; }
    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    public Hair getHair() { return hair; }
    public void setHair(Hair hair) { this.hair = hair; }
    public Bank getBank() { return bank; }
    public void setBank(Bank bank) { this.bank = bank; }
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public Crypto getCrypto() { return crypto; }
    public void setCrypto(Crypto crypto) { this.crypto = crypto; }
}
