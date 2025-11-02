package com.bcpraha.prj.psafs.bl.facade.protocol.carmodel;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelOptionData;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionTransactionEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelOptionData}
 * </p>
 * <p>
 * Description: Protocol request car model option data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.03.2022 15:12
 */
public class BCcProtocolRequestCarModelOptionData implements BCiProtocolRequestCarModelOptionData {

	private final BCcDataId carModelOptionId;
	private final Boolean currentSelected;
	private final BigDecimal currentDiscount;
	private final BigDecimal currentDiscountAmount;
	private Boolean selected;
	private BigDecimal discount;
	private BigDecimal discountAmount;
	private Boolean deleted;

	/**
	 * @param aProtocolRequestCarModelOptionEO protocol request car model option
	 */
	public BCcProtocolRequestCarModelOptionData(BCcProtocolRequestCarModelOptionEO aProtocolRequestCarModelOptionEO) {
		this(aProtocolRequestCarModelOptionEO, null);
	}

	/**
	 * @param aProtocolRequestCarModelOptionTransactionEO protocol request car model option transaction
	 */
	public BCcProtocolRequestCarModelOptionData(BCcProtocolRequestCarModelOptionTransactionEO aProtocolRequestCarModelOptionTransactionEO) {
		this(null, aProtocolRequestCarModelOptionTransactionEO);
	}

	/**
	 * @param aProtocolRequestCarModelOptionEO protocol request car model option
	 * @param aProtocolRequestCarModelOptionTransactionEO protocol request car model option transaction
	 */
	private BCcProtocolRequestCarModelOptionData(
			BCcProtocolRequestCarModelOptionEO aProtocolRequestCarModelOptionEO,
			BCcProtocolRequestCarModelOptionTransactionEO aProtocolRequestCarModelOptionTransactionEO) {

		if (aProtocolRequestCarModelOptionEO != null) {
			carModelOptionId = aProtocolRequestCarModelOptionEO.getCarModelOption().getCarModelOptionId();
			currentSelected = aProtocolRequestCarModelOptionEO.getCurrentSelected();
			currentDiscount = aProtocolRequestCarModelOptionEO.getCurrentDiscount();
			currentDiscountAmount = aProtocolRequestCarModelOptionEO.getCurrentDiscountAmount();

			selected = aProtocolRequestCarModelOptionEO.getSelected();
			discount = aProtocolRequestCarModelOptionEO.getDiscount();
			discountAmount = aProtocolRequestCarModelOptionEO.getDiscountAmount();
			deleted = aProtocolRequestCarModelOptionEO.getDeleted();
		}
		else if (aProtocolRequestCarModelOptionTransactionEO != null) {
			BCcProtocolRequestCarModelOptionEO protocolRequestCarModelOptionEO = aProtocolRequestCarModelOptionTransactionEO.getProtocolRequestCarModelOption();
			if (protocolRequestCarModelOptionEO != null) {
				carModelOptionId = protocolRequestCarModelOptionEO.getCarModelOptionId();
				currentSelected = protocolRequestCarModelOptionEO.getCurrentSelected();
				currentDiscount = protocolRequestCarModelOptionEO.getCurrentDiscount();
				currentDiscountAmount = protocolRequestCarModelOptionEO.getCurrentDiscountAmount();
			}
			else {
				carModelOptionId = aProtocolRequestCarModelOptionTransactionEO.getCarModelOption().getCarModelOptionId();
				currentSelected = null;
				currentDiscount = null;
				currentDiscountAmount = null;
			}

			selected = aProtocolRequestCarModelOptionTransactionEO.getSelected();
			discount = aProtocolRequestCarModelOptionTransactionEO.getDiscount();
			discountAmount = aProtocolRequestCarModelOptionTransactionEO.getDiscountAmount();
			deleted = aProtocolRequestCarModelOptionTransactionEO.isDeleted();
		}
		else {
			throw new IllegalArgumentException("Option or option transcaction must not be null");
		}
	}

	@Override
	public BCcDataId getCarModelOptionId() {
		return carModelOptionId;
	}

	@Override
	public Boolean getCurrentSelected() {
		return currentSelected;
	}

	@Override
	public BigDecimal getCurrentDiscount() {
		return currentDiscount;
	}

	@Override
	public BigDecimal getCurrentDiscountAmount() {
		return currentDiscountAmount;
	}

	@Override
	public Boolean getSelected() {
		return selected;
	}

	@Override
	public BigDecimal getDiscount() {
		return discount;
	}

	/**
	 * @param aSelected selected
	 */
	public void setSelected(Boolean aSelected) {
		selected = aSelected;
	}

	/**
	 * @param aDiscount discount
	 */
	public void setDiscount(BigDecimal aDiscount) {
		discount = aDiscount;
	}

	@Override
	public BigDecimal getDiscountAmount() {
		return discountAmount;
	}

	/**
	 * @param aDiscountAmount discount amount
	 */
	public void setDiscountAmount(BigDecimal aDiscountAmount) {
		discountAmount = aDiscountAmount;
	}

	@Override
	public Boolean getDeleted() {
		return deleted;
	}

	/**
	 * @param aDeleted deleted
	 */
	public void setDeleted(Boolean aDeleted) {
		deleted = aDeleted;
	}

}
