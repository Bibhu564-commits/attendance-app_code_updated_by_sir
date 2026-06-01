package com.attendance.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    private String subject;

    private String remarks;

    @Column(nullable = false, updatable = false)
    private LocalDateTime markedAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marked_by")
    private User markedBy;

    public enum Status {
        PRESENT, ABSENT, LATE, EXCUSED
    }
    
    

	/**
	 * @param id
	 * @param user
	 * @param date
	 * @param status
	 * @param subject
	 * @param remarks
	 * @param markedAt
	 * @param markedBy
	 */
	public Attendance(Long id, User user, LocalDate date, Status status, String subject, String remarks,
			LocalDateTime markedAt, User markedBy) {
		super();
		this.id = id;
		this.user = user;
		this.date = date;
		this.status = status;
		this.subject = subject;
		this.remarks = remarks;
		this.markedAt = markedAt;
		this.markedBy = markedBy;
	}
	
	

	/**
	 * 
	 */
	public Attendance() {
		super();
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public LocalDateTime getMarkedAt() {
		return markedAt;
	}

	public void setMarkedAt(LocalDateTime markedAt) {
		this.markedAt = markedAt;
	}

	public User getMarkedBy() {
		return markedBy;
	}

	public void setMarkedBy(User markedBy) {
		this.markedBy = markedBy;
	}
    
    
}
