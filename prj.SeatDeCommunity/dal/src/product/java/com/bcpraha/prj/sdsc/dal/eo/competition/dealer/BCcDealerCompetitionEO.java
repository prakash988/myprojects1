package com.bcpraha.prj.sdsc.dal.eo.competition.dealer;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerCompetitionEO}
 * </p>
 * <p>
 * Description: Dealer competition EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2011 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 23.2.2011 14:43:48
 */

@Entity
@Table(name = BCcgMetadata.DSC_DEALER_COMPETITION_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DSC_DEALER_COMPETITION_ENTITY.COMPETITION_ID_FIELD_NAME)
public class BCcDealerCompetitionEO extends BCcCompetitionEO {

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_DEALER_COMPETITION_ENTITY.SALE_REPORTING_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_DEALER_COMPETITION_ENTITY.SALE_REPORTING_START_DATE_NULLABLE)
	private Date saleReportingStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_DEALER_COMPETITION_ENTITY.SALE_REPORTING_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_DEALER_COMPETITION_ENTITY.SALE_REPORTING_END_DATE_NULLABLE)
	private Date saleReportingEndDate;

//	@OneToMany(mappedBy = "fDealerCompetition", fetch = FetchType.LAZY, cascade = {
//		CascadeType.ALL
//	})
//	@OrderBy(value = "fSortOrder")
//	private Collection<BCcDealerEvaluationGroupEO> fDealerEvaluationGroupCollection = new ArrayList<BCcDealerEvaluationGroupEO>();
//
//	@OneToMany(mappedBy = "fDealerCompetition", fetch = FetchType.LAZY, cascade = {
//		CascadeType.ALL
//	})
//	@OrderBy(value = "fPeriodStartDate")
//	private Collection<BCcDealerEvaluationPeriodEO> fDealerEvaluationPeriodCollection = new ArrayList<BCcDealerEvaluationPeriodEO>();

	/**
	 * Constructs {@link BCcDealerCompetitionEO}
	 */
	public BCcDealerCompetitionEO() {
		super();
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
	
}
