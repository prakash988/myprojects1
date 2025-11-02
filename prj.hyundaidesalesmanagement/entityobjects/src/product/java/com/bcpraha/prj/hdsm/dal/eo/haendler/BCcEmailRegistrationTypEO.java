package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcEmailRegistrationTypEO}
 * </p>
 * <p>
 * Description: BCcEmailRegistrationTypEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 07.08.2020 11:50
 */
@Entity
@Table(name = BCcgDbMetadata.EMAIL_REGISTRATION_TYP_ENTITY.ENTITY_NAME)
public class BCcEmailRegistrationTypEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.EMAIL_REGISTRATION_TYP_ENTITY.ID_EMAIL_REGISTRATION_TYP__NAME, unique = true)
	private Long idEmailRegistrationTyp;

	@Nullable(BCcgDbMetadata.EMAIL_REGISTRATION_TYP_ENTITY.PROGRAM_CODE__NULLABLE)
	@Size(max = BCcgDbMetadata.EMAIL_REGISTRATION_TYP_ENTITY.PROGRAM_CODE__LENGTH)
	@Column(name = BCcgDbMetadata.EMAIL_REGISTRATION_TYP_ENTITY.PROGRAM_CODE__NAME)
	private String code;

	@Nullable(BCcgDbMetadata.EMAIL_REGISTRATION_TYP_ENTITY.NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.EMAIL_REGISTRATION_TYP_ENTITY.NAME__LENGTH)
	@Column(name = BCcgDbMetadata.EMAIL_REGISTRATION_TYP_ENTITY.NAME__NAME)
	private String name;

	/**
	 * Constructs {@link BCcEmailRegistrationTypEO}
	 */
	public BCcEmailRegistrationTypEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdEmailRegistrationTyp();
	}

	/**
	 * @return the idEmailRegistrationTyp
	 */
	public Long getIdEmailRegistrationTyp() {
		return idEmailRegistrationTyp;
	}

	@Override
	public Long getItemId() {
		return getIdEmailRegistrationTyp();
	}

	/**
	 * @return the codeName
	 */
	public String getCode() {
		return code;
	}

	@Override
	public String getItemCode() {
		return getCode();
	}

	/**
	 * @return the name of registration type
	 */
	public String getName() {
		return name;
	}

	/**
	 * @param aCode the codeName to set
	 */
	public void setCode(String aCode) {
		code = aCode;
	}

	/**
	 * @param aName the name to set
	 */
	public void setName(String aName) {
		name = aName;
	}

	@Override
	public String getItemName() {
		return getCode();
	}

}
