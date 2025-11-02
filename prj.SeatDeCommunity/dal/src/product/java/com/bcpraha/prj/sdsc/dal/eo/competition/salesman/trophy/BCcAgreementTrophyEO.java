package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.eo.participation.BCcAgreementEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcAgreementTrophyEO}
 * </p>
 * <p>
 * Description: Agreement trophy EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/15/2018 3:56 PM
 */
@Entity
@Table(name = BCcgMetadata.DSC_AGREEMENT_TROPHY_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_AGREEMENT_TROPHY_ENTITY.TROPHY_ID_FIELD_NAME)
public class BCcAgreementTrophyEO extends BCcTrophyEO {

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_AGREEMENT_TROPHY_ENTITY.AGREEMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_AGREEMENT_TROPHY_ENTITY.AGREEMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_AGREEMENT_TROPHY_ENTITY.AGREEMENT_ID_NULLABLE)
	private BCcAgreementEO agreement;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_AGREEMENT_TROPHY_ENTITY.AGREEMENT_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_AGREEMENT_TROPHY_ENTITY.AGREEMENT_DATE_NULLABLE)
	private Date agreementDate;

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
	 * @return the agreementDate
	 */
	public Date getAgreementDate() {
		return agreementDate;
	}

	/**
	 * @param aAgreementDate the agreementDate to set
	 */
	public void setAgreementDate(Date aAgreementDate) {
		agreementDate = aAgreementDate;
	}
}
