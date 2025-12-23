package com.blog_app.demo.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "posts")
public class Post {

        @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable=false)
        private String title;

        @Lob
        @Column(nullable=false)
        private String content;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name="author_id", nullable=false)
        private User author;

        private Instant createdAt = Instant.now();
        private Instant updatedAt = Instant.now();

        @PreUpdate
        public void setUpdatedAt() {
            this.updatedAt = Instant.now();
        }

//        public Object getAuthorId() {
//                return
//        }

//        public void setAuthorId(Object authorId) {
//        }
}
