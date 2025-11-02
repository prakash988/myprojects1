package com.bcpraha.prj.sdsc.dal.eo.participation;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcUserAgreementEO}
 * </p>
 * <p>
 * Description: User agreement EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 15.12.2010 14:14:58
 * @version $Rev: 2490 $
 */

@Entity
@Table(name = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcUserAgreementEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.USER_AGREEMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.USER_AGREEMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.USER_AGREEMENT_ID_NULLABLE, unique = true)
	private BCcDataId userAgreementId;

	@Nullable(BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.AGREEMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.AGREEMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.AGREEMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.AGREEMENT_ID_NULLABLE)
	private BCcAgreementEO agreement;

	@Nullable(BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	@Nullable(BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.AGREEMENT_ID_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.AGREEMENT_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_USER_AGREEMENT_ENTITY.AGREEMENT_DATE_NULLABLE)
	private Date acceptanceDate;

	/**
	 * Constructs {@link BCcUserAgreementEO}
	 */
	public BCcUserAgreementEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getUserAgreementId();
	}

	/**
	 * @return the userAgreementId
	 */
	public BCcDataId getUserAgreementId() {
		return userAgreementId;
	}

	/**
	 * @return the agreement
	 */
	public BCcAgreementEO getAgreement() {
		return agreement;
	}

	/**
	 * @param aAgreement the agreement to set
	 */
	public void setAgreement(BCcAgreementEO aAgreement) {
		agreement = aAgreement;
	}

	/**
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

	/**
	 * @return the acceptanceDate
	 */
	public Date getAcceptanceDate() {
		return acceptanceDate;
	}

	/**
	 * @param aAcceptanceDate the acceptanceDate to set
	 */
	public void setAcceptanceDate(Date aAcceptanceDate) {
		acceptanceDate = aAcceptanceDate;
	}

}
