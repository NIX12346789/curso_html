package com.agency.LinkDomain.LinkUser;
import java.time.LocalDateTime;

import com.agency.LinkDomain.Link.LinkEntity;
import com.agency.LinkDomain.User.UserEntity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "t_link_user")
public class LinkUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_link_user")
    private Long idLinkUser;

    @ManyToOne
    @JoinColumn(name = "id_Link", nullable = false)
    private LinkEntity link;

    @ManyToOne
    @JoinColumn(name = "id_user", nullable = false)
    private UserEntity user;
    
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

}



