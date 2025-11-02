/**
 * SalesRegistrationFindDialogController
 *
 * @author petr.darbujan
 * @since 26.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SalesRegistrationSearchDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSalesRegistrationSearchDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'Ext.util.Base64',
		'SDSC.i18n'
	],

	/**
	 * @event recordposition
	 * @param {SDSC.common.RecordPositionInResultSetOTO} recordPosition
	 * @param {Number | null} year
	 * @param {BC.LocalizedEnumOTO | null} saleRegistrationFilterType
	 */

	/**
	 * @param {Ext.field.Radio} radio
	 * @param {Boolean} newValue
	 * @param {Boolean} oldValue
	 */
	onSaleRegistrationTypeCommissionNumberChange: function (radio, newValue, oldValue) {
		var commissionNumberField = this.lookupReference('commissionNumber'),
			commissionYearField = this.lookupReference('commissionYear');

		commissionNumberField.setDisabled(!newValue);
		commissionYearField.setDisabled(!newValue);

		if (newValue) {
			this.getViewModel().set('saleRegistrationType', radio.getValue())
		} else {
			commissionNumberField.setValue(null);
			commissionYearField.setSelection(null);
		}
	},

	/**
	 * @param {Ext.field.Radio} radio
	 * @param {Boolean} newValue
	 * @param {Boolean} oldValue
	 */
	onSaleRegistrationTypeCommissionYearChange: function (radio, newValue, oldValue) {
		var vinField = this.lookupReference('vin');

		vinField.setDisabled(!newValue);

		if (newValue) {
			this.getViewModel().set('saleRegistrationType', radio.getValue())
		} else {
			vinField.setValue(null);
		}
	},

	onSave: function () {
		var v = this.getView(),
			vm = this.getViewModel(),
			me = this;
		/** @type {Object} */
		var params,
			form = v.down('formpanel');

		if (!form.isValid()) {
			return;
		}

		params = form.getValues();
		params['recordCount'] = 25;

		if (Ext.isEmpty(params['SaleRegistrationType'])) {
			return;
		}

		v.mask();

		BC.utils.RequestUtils
			.ajax({
				url: 'salesRegistration/findSaleRegistration.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {SDSC.sales.SaleRegistrationSearchResultOTO} data */
					var data = result.data;
					if (result.success && data) {
						if (data.saleRegistrationExist) {
							vm.set('infoMsg', '');
							if (data.saleRegistrationRecordPosition) {
								if (data.salesmanContextChangeNeeded) {
									if (BC.utils.BehaviorUtils.isEnabled(data.salesmanContextSelectionPermissionLevel)) {
										me.doAfterSalesmanContextChanged(data);
										return;
									} else {
										vm.set('infoMsg', SDSC.i18n.text.msg.car.was.not.FOUND);
									}
								} else {
									v.fireEvent('recordposition', data.saleRegistrationRecordPosition, data.year, data.saleRegistrationFilterType);
								}
								v.destroy();
							}
						} else {
							vm.set('infoMsg', SDSC.i18n.text.msg.car.was.not.FOUND);
						}
					}
				}
			)
			.always(v.unmask, v)
			.done();
	},

	/**
	 *
	 * @param {SDSC.sales.SaleRegistrationSearchResultOTO} data
	 */
	doAfterSalesmanContextChanged: function (data) {
		var v = this.getView(),
			vm = this.getViewModel(),
			me = this,
			params = { salesmanId: data.salesmanId };

		v.mask();

		BC.utils.RequestUtils
			.ajax({
				url: 'system/changeEmulatedSalesmanContext.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					if (result.success) {
						me.redirectTo(SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST.routeName + '/' +
							Ext.util.Base64.encode(Ext.JSON.encode({
								saleRegistrationId: data.saleRegistrationRecordPosition.recordId
							})),
							true);
						v.destroy();
					}
				}
			)
			.always(v.unmask, v)
			.done();
	}

});