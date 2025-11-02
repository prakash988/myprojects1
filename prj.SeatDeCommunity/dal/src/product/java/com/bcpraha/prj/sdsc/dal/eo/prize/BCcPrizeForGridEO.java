package com.bcpraha.prj.sdsc.dal.eo.prize;

import java.math.BigDecimal;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPrizeForGridEO}
 * </p>
 * <p>
 * Description: Prize for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 5/15/2019 9:59 AM
 */
@Entity
@Table(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcPrizeForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.PRIZE_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId prizeId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_DEPARTMENT_ENTITY.DEPARTMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.DEPARTMENT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId departmentId;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer year;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.PRIZE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String prizeName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.PRIZE_AVAILABLE_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date prizeAvailableAt;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.PRIZE_AVAILABLE_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer prizeAvailableYear;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal price;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.PRIZE_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer priceCount;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.TOTAL_PRICE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal totalPrice;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.REFUSAL_DEADLINE_FIELD_NAME, insertable = false, updatable = false)
	private Date refusalDeadline;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.SALESMAN_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesmanId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.MEMBER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId memberId;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.WON_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String wonByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.WON_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date wonAt;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.ACCEPTED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String acceptedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.ACCEPTED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date acceptedAt;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.REFUSED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String refusedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.REFUSED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date refusedAt;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String description;

	@Column(name = BCcgMetadata.V_PRIZE_FOR_GRID_ENTITY.IS_DOCUMENT_ATTACHED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isDocumentAttached;

	@Override
	protected Object getBusinessKey() {
		return getPrizeId();
	}

	/**
	 * Gets prizeId
	 *
	 * @return prizeId
	 */
	public BCcDataId getPrizeId() {
		return prizeId;
	}

	/**
	 * @return the departmentId
	 */
	public BCcDataId getDepartmentId() {
		return departmentId;
	}

	/**
	 * Gets year
	 *
	 * @return year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * Gets prizeName
	 *
	 * @return prizeName
	 */
	public String getPrizeName() {
		return prizeName;
	}

	/**
	 * Gets prizeAvailableAt
	 *
	 * @return prizeAvailableAt
	 */
	public Date getPrizeAvailableAt() {
		return prizeAvailableAt;
	}

	/**
	 * @return the prizeAvailableYear
	 */
	public Integer getPrizeAvailableYear() {
		return prizeAvailableYear;
	}

	/**
	 * Gets price
	 *
	 * @return price
	 */
	public BigDecimal getPrice() {
		return price;
	}

	/**
	 * Gets priceCount
	 *
	 * @return priceCount
	 */
	public Integer getPriceCount() {
		return priceCount;
	}

	/**
	 * Gets totalPrice
	 *
	 * @return totalPrice
	 */
	public BigDecimal getTotalPrice() {
		return totalPrice;
	}

	/**
	 * Gets active
	 *
	 * @return active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Gets refusal dead line
	 *
	 * @return refusalDeadline
	 */
	public Date getRefusalDeadline() {
		return refusalDeadline;
	}

	/**
	 * Gets salesman id
	 *
	 * @return salesmanId
	 */
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

	/**
	 * @return the memberId
	 */
	public BCcDataId getMemberId() {
		return memberId;
	}

	/**
	 * Gets won by user name
	 *
	 * @return wonByUserName
	 */
	public String getWonByUserName() {
		return wonByUserName;
	}

	/**
	 * Gets won at
	 *
	 * @return wonAt
	 */
	public Date getWonAt() {
		return wonAt;
	}

	/**
	 * Gets accepted by user name
	 *
	 * @return acceptedByUserName
	 */
	public String getAcceptedByUserName() {
		return acceptedByUserName;
	}

	/**
	 * Gets accepted at
	 *
	 * @return acceptedAt
	 */
	public Date getAcceptedAt() {
		return acceptedAt;
	}

	/**
	 * Gets refused by user name
	 *
	 * @return refusedByUserName
	 */
	public String getRefusedByUserName() {
		return refusedByUserName;
	}

	/**
	 * Gets refused at
	 *
	 * @return refusedAt
	 */
	public Date getRefusedAt() {
		return refusedAt;
	}

	/**
	 * Gets description
	 *
	 * @return description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @return the documentAttached
	 */
	public boolean isDocumentAttached() {
		return isDocumentAttached;
	}
}
