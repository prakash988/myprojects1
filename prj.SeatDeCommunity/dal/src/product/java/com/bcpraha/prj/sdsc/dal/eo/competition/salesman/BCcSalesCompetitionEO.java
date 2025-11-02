package com.bcpraha.prj.sdsc.dal.eo.competition.salesman;

import java.util.Collection;
import java.util.Date;
import java.util.HashSet;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.OneToMany;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesCompetitionEO}
 * </p>
 * <p>
 * Description: Sales competition EO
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
@Table(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.COMPETITION_ID_FIELD_NAME)
public class BCcSalesCompetitionEO extends BCcCompetitionEO {

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALESMAN_REG_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALESMAN_REG_START_DATE_NULLABLE)
	private Date salesmanRegistrationStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALESMAN_REG_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALESMAN_REG_END_DATE_NULLABLE)
	private Date salesmanRegistrationEndDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALE_REGISTRATION_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALE_REGISTRATION_START_DATE_NULLABLE)
	private Date saleRegistrationStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALE_REGISTRATION_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALE_REGISTRATION_END_DATE_NULLABLE)
	private Date saleRegistrationEndDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SELLING_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SELLING_START_DATE_NULLABLE)
	private Date sellingStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SELLING_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SELLING_END_DATE_NULLABLE)
	private Date sellingEndDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALE_REPORTING_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALE_REPORTING_START_DATE_NULLABLE)
	private Date saleReportingStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALE_REPORTING_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.SALE_REPORTING_END_DATE_NULLABLE)
	private Date saleReportingEndDate;

	@Column(name = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.IS_PRIZE_GENERATION_EXECUTED_FIELD_NAME, nullable = BCcgMetadata.DSC_SALES_COMPETITION_ENTITY.IS_PRIZE_GENERATION_EXECUTED_NULLABLE)
	private boolean isPrizeGenerationExecuted;

	@OneToMany(mappedBy = BCcgEntityMetadata.SALE_EVALUATION_GROUP_EO.SALES_COMPETITION, fetch = FetchType.LAZY, cascade = {
			CascadeType.ALL
	})
	private final Collection<BCcSaleEvaluationGroupEO> saleEvaluationGroupCollection = new HashSet<>();

	/**
	 * Constructs {@link BCcSalesCompetitionEO}
	 */
	public BCcSalesCompetitionEO() {
		super();
	}

	/**
	 * @return the salesmanRegistrationStartDate
	 */
	public Date getSalesmanRegistrationStartDate() {
		return salesmanRegistrationStartDate;
	}

	/**
	 * @param aSalesmanRegistrationStartDate the salesmanRegistrationStartDate to set
	 */
	public void setSalesmanRegistrationStartDate(Date aSalesmanRegistrationStartDate) {
		salesmanRegistrationStartDate = aSalesmanRegistrationStartDate;
	}

	/**
	 * @return the salesmanRegistrationEndDate
	 */
	public Date getSalesmanRegistrationEndDate() {
		return salesmanRegistrationEndDate;
	}

	/**
	 * @param aSalesmanRegistrationEndDate the salesmanRegistrationEndDate to set
	 */
	public void setSalesmanRegistrationEndDate(Date aSalesmanRegistrationEndDate) {
		salesmanRegistrationEndDate = aSalesmanRegistrationEndDate;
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
	 * @return the prizeGenerationExecuted
	 */
	public boolean isPrizeGenerationExecuted() {
		return isPrizeGenerationExecuted;
	}

	/**
	 * @param aPrizeGenerationExecuted the prizeGenerationExecuted
	 */
	public void setPrizeGenerationExecuted(boolean aPrizeGenerationExecuted) {
		isPrizeGenerationExecuted = aPrizeGenerationExecuted;
	}

	/**
	 * @return the saleEvaluationGroupCollection
	 */
	public Collection<BCcSaleEvaluationGroupEO> getSaleEvaluationGroupCollection() {
		return saleEvaluationGroupCollection;
	}

}
