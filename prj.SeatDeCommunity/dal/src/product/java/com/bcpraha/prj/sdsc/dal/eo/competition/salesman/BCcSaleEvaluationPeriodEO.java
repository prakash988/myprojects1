package com.bcpraha.prj.sdsc.dal.eo.competition.salesman;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSaleEvaluationPeriodEO}
 * </p>
 * <p>
 * Description: Sale evaluation period EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2490 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SEQUENCE_NAME)
})
public class BCcSaleEvaluationPeriodEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_EVALUATION_PERIOD_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_EVALUATION_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_EVALUATION_PERIOD_ID_NULLABLE, unique = true)
	private BCcDataId saleEvaluationPeriodId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_EVALUATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	private BCcSaleEvaluationGroupEO saleEvaluationGroup;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_REGISTRATION_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_REGISTRATION_START_DATE_NULLABLE)
	private Date saleRegistrationStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_REGISTRATION_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_REGISTRATION_END_DATE_NULLABLE)
	private Date saleRegistrationEndDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SELLING_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SELLING_START_DATE_NULLABLE)
	private Date sellingStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SELLING_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SELLING_END_DATE_NULLABLE)
	private Date sellingEndDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_REPORTING_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_REPORTING_START_DATE_NULLABLE)
	private Date saleReportingStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_REPORTING_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.SALE_REPORTING_END_DATE_NULLABLE)
	private Date saleReportingEndDate;

	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.MAX_SALE_REGISTRATION_DELAY_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_PERIOD_ENTITY.MAX_SALE_REGISTRATION_DELAY_NULLABLE)
	private Integer maximalSaleRegistrationDelayInDays;

	/**
	 * Constructs {@link BCcSaleEvaluationPeriodEO}
	 */
	public BCcSaleEvaluationPeriodEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSaleEvaluationPeriodId();
	}

	/**
	 * @return the saleEvaluationPeriodId
	 */
	public BCcDataId getSaleEvaluationPeriodId() {
		return saleEvaluationPeriodId;
	}

	/**
	 * @return the saleEvaluationGroup
	 */
	public BCcSaleEvaluationGroupEO getSaleEvaluationGroup() {
		return saleEvaluationGroup;
	}

	/**
	 * @param aSaleEvaluationGroup the saleEvaluationGroup to set
	 */
	public void setSaleEvaluationGroup(BCcSaleEvaluationGroupEO aSaleEvaluationGroup) {
		saleEvaluationGroup = aSaleEvaluationGroup;
	}

	/**
	 * @return the saleRegistrationStartDate
	 */
	public Date getSaleRegistrationStartDate() {
		return saleRegistrationStartDate;
	}

	/**
	 * @param aSaleRegistrationStartDate the saleRegistrationStartDate to set
	 */
	public void setSaleRegistrationStartDate(Date aSaleRegistrationStartDate) {
		saleRegistrationStartDate = aSaleRegistrationStartDate;
	}

	/**
	 * @return the saleRegistrationEndDate
	 */
	public Date getSaleRegistrationEndDate() {
		return saleRegistrationEndDate;
	}

	/**
	 * @param aSaleRegistrationEndDate the saleRegistrationEndDate to set
	 */
	public void setSaleRegistrationEndDate(Date aSaleRegistrationEndDate) {
		saleRegistrationEndDate = aSaleRegistrationEndDate;
	}

	/**
	 * @return the sellingStartDate
	 */
	public Date getSellingStartDate() {
		return sellingStartDate;
	}

	/**
	 * @param aSellingStartDate the sellingStartDate to set
	 */
	public void setSellingStartDate(Date aSellingStartDate) {
		sellingStartDate = aSellingStartDate;
	}

	/**
	 * @return the sellingEndDate
	 */
	public Date getSellingEndDate() {
		return sellingEndDate;
	}

	/**
	 * @param aSellingEndDate the sellingEndDate to set
	 */
	public void setSellingEndDate(Date aSellingEndDate) {
		sellingEndDate = aSellingEndDate;
	}

	/**
	 * @return the saleReportingStartDate
	 */
	public Date getSaleReportingStartDate() {
		return saleReportingStartDate;
	}

	/**
	 * @param aSaleReportingStartDate the saleReportingStartDate to set
	 */
	public void setSaleReportingStartDate(Date aSaleReportingStartDate) {
		saleReportingStartDate = aSaleReportingStartDate;
	}

	/**
	 * @return the saleReportingEndDate
	 */
	public Date getSaleReportingEndDate() {
		return saleReportingEndDate;
	}

	/**
	 * @param aSaleReportingEndDate the saleReportingEndDate to set
	 */
	public void setSaleReportingEndDate(Date aSaleReportingEndDate) {
		saleReportingEndDate = aSaleReportingEndDate;
	}

	/**
	 * @return the maximalSaleRegistrationDelayInDays
	 */
	public Integer getMaximalSaleRegistrationDelayInDays() {
		return maximalSaleRegistrationDelayInDays;
	}

	/**
	 * @param aMaximalSaleRegistrationDelayInDays the maximalSaleRegistrationDelayInDays to set
	 */
	public void setMaximalSaleRegistrationDelayInDays(Integer aMaximalSaleRegistrationDelayInDays) {
		maximalSaleRegistrationDelayInDays = aMaximalSaleRegistrationDelayInDays;
	}

}
