package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcEmailRegistrationEO}
 * </p>
 * <p>
 * Description: BCcEmailRegistration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 12:03
 */
@Entity
@Table(name = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.ENTITY_NAME)
public class BCcEmailRegistrationEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.ID_EMAIL_REGISTRATION__NAME, unique = true)
	private Long idEmailRegistration;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.ID_EMAIL_REGISTRATION_TYP__NULLABLE)
	@JoinColumn(name = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.ID_EMAIL_REGISTRATION_TYP__NAME)
	@Nullable(value = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.ID_EMAIL_REGISTRATION_TYP__NULLABLE)
	private BCcEmailRegistrationTypEO emailRegistrationTyp;

	@Nullable(BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.ID_HAENDLER__NULLABLE)
	@Column(name = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.ID_HAENDLER__NAME)
	private Long idHaendler;

	@Size(max = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.EMAIL__LENGTH)
	@Nullable(value = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.EMAIL__NULLABLE)
	@Column(name = BCcgDbMetadata.EMAIL_REGISTRATION_ENTITY.EMAIL__NAME)
	private String email;

	/**
	 * @brief Constructs {@link BCcEmailRegistrationEO}
	 */
	public BCcEmailRegistrationEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return idEmailRegistration;
	}

	/**
	 * @return the emailRegistrationTyp
	 */
	public BCcEmailRegistrationTypEO getEmailRegistrationTyp() {
		return emailRegistrationTyp;
	}

	/**
	 * @param aEmailRegistrationTyp the emailRegistrationTyp
	 */
	public void setEmailRegistrationTyp(BCcEmailRegistrationTypEO aEmailRegistrationTyp) {
		emailRegistrationTyp = aEmailRegistrationTyp;
	}

	/**
	 * @return the idEmailRegistration
	 */
	public Long getIdEmailRegistration() {
		return idEmailRegistration;
	}

	/**
	 * @return the idHaendler
	 */
	public Long getIdHaendler() {
		return idHaendler;
	}

	/**
	 * @param aIdHaendler the idHaendler
	 */
	public void setIdHaendler(Long aIdHaendler) {
		idHaendler = aIdHaendler;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}
}
