package com.bcpraha.prj.hdsm.dal.eo.system;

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
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcNachrichtEO}
 * </p>
 * <p>
 * Description: BCcNachrichtEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 7/1/2020 7:32 AM
 */
@Entity
@Table(name = BCcgDbMetadata.NACHRICHT_ENTITY.ENTITY_NAME)
public class BCcNachrichtEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.NACHRICHT_ENTITY.ID_NACHRICHT__NAME, unique = true)
	private Long idNachricht;

	@Nullable(value = BCcgDbMetadata.NACHRICHT_ENTITY.NACHRICHT_TEXT__NULLABLE)
	@Size(max = BCcgDbMetadata.NACHRICHT_ENTITY.NACHRICHT_TEXT__LENGTH)
	@Column(name = BCcgDbMetadata.NACHRICHT_ENTITY.NACHRICHT_TEXT__NAME)
	private String nachrichtText;

	@Nullable(value = BCcgDbMetadata.NACHRICHT_ENTITY.IST_HOME_NACHRICHT__NULLABLE)
	@Column(name = BCcgDbMetadata.NACHRICHT_ENTITY.IST_HOME_NACHRICHT__NAME)
	private Boolean istHomeNachricht;

	/**
	 * Constructs {@link BCcNachrichtEO}
	 */
	public BCcNachrichtEO() {
		super();
	}

	/**
	 * @return the idNachricht
	 */
	public Long getIdNachricht() {
		return idNachricht;
	}

	/**
	 * @return the nachrichtText
	 */
	public String getNachrichtText() {
		return nachrichtText;
	}

	/**
	 * @param aNachrichtText the nachrichtText
	 */
	public void setNachrichtText(String aNachrichtText) {
		nachrichtText = aNachrichtText;
	}

	/**
	 * @return the istHomeNachricht
	 */
	public Boolean getIstHomeNachricht() {
		return istHomeNachricht;
	}

	/**
	 * @param aIstHomeNachricht the istHomeNachricht
	 */
	public void setIstHomeNachricht(Boolean aIstHomeNachricht) {
		istHomeNachricht = aIstHomeNachricht;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdNachricht();
	}


}
