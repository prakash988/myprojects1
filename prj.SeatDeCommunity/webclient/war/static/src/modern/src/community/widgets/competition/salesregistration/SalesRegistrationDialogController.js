/**
 * TODO - add description
 *
 * @author petr.darbujan
 * @since 18.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesregistration.SalesRegistrationDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscSalesRegistrationDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.modelGen.filter.DataFilterITOModel',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.i18n',
		'SDSC.modelGen.sales.AvailableSaleItemTOModel'
	],

	onDialogInit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.mask();

		BC.utils.RequestUtils
			.ajax({
				url: 'salesRegistration/readSaleRegistrationCreationData.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {SDSC.sales.SaleRegistrationCreationDataOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					vm.set('salesmanNumber', data.salesmanNumber);
					vm.set('dealerNumber', data.dealerNumber);
					vm.set('salesmanId', data.salesmanId);
					vm.getStore('salesmanSaleListStore').loadRawData(data.availableSalesmanSaleList);
					vm.getStore('dealerSaleListStore').loadRawData(data.availableDealerSaleList);
					//vm.notify();
				}
			})
			.always(v.unmask.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.dataview.DataView} component
	 * @param {Ext.data.Model/Ext.data.Model[]} selected
	 */
	onGridRowSelect: function (component, selected) {
		this.getViewModel().set('selectedSaleItem', (Ext.isArray(selected) && selected.length === 1) ? selected[0] : selected);
	},

	/**
	 * @param {Ext.field.Radio} radio
	 * @param {Boolean} newValue
	 * @param {Boolean} oldValue
	 */
	onSaleRegistrationTypeCommissionNumberChange: function (radio, newValue, oldValue) {
		var commissionNumberField = this.lookupReference('commissionNumber'),
			commissionYearField = this.lookupReference('commissionYear'),
			vinField = this.lookupReference('vin'),
			vm = this.getViewModel();

		commissionNumberField.setDisabled(!newValue);
		commissionYearField.setDisabled(!newValue);
		vinField.setDisabled(!newValue);

		if (newValue) {
			vm.set('selectedSaleItem', null);
			vm.set('saleRegistrationType', radio.getValue());
		} else {
			commissionNumberField.setValue(null);
			commissionYearField.setSelection(null);
			vinField.setValue(null);
		}
	},

	/**
	 * @param {Ext.field.ComboBox} component
	 * @param {Ext.data.Model} newValue
	 * @param {Ext.data.Model} oldValue
	 */
	onCommissionChange: function (component, newValue, oldValue) {
		var vinField = this.lookupReference('vin'),
			saleRegistrationTyp = this.getViewModel().get('saleRegistrationType');

		if (saleRegistrationTyp !== SDSC.EnumMetadata.sale.SaleRegistrationType.constants.MANUAL.name) {
			return;
		}

		vinField.setDisabled(!!newValue);
		vinField.setValue(null);
	},

	/**
	 * @param {Ext.field.Field} component
	 * @param {String} newValue
	 * @param {String} oldValue
	 */
	onVinChange: function (component, newValue, oldValue) {
		var commissionNumberField = this.lookupReference('commissionNumber'),
			commissionYearField = this.lookupReference('commissionYear'),
			saleRegistrationTyp = this.getViewModel().get('saleRegistrationType');

		if (saleRegistrationTyp !== SDSC.EnumMetadata.sale.SaleRegistrationType.constants.MANUAL.name) {
			return;
		}

		commissionNumberField.setDisabled(!!newValue);
		commissionYearField.setDisabled(!!newValue);

		commissionNumberField.setValue(null);
		commissionYearField.setSelection(null);
	},

	/**
	 * @param {Ext.field.Radio} radio
	 * @param {Boolean} newValue
	 * @param {Boolean} oldValue
	 */
	onSaleRegistrationTypeNadinDealerChange: function (radio, newValue, oldValue) {
		if (newValue) {
			this.getViewModel().set('saleRegistrationType', radio.getValue());
			this.getViewModel().set('selectedSaleItem', null);
		}
	},

	/**
	 * @param {Ext.field.Radio} radio
	 * @param {Boolean} newValue
	 * @param {Boolean} oldValue
	 */
	onSaleRegistrationTypNadinChange: function (radio, newValue, oldValue) {
		if (newValue) {
			this.getViewModel().set('saleRegistrationType', radio.getValue());
			this.getViewModel().set('selectedSaleItem', null);
		}
	},

	onSalesRegistrationConfirmation: function (button) {
		button.up('bcDialogWindow').hide();
		this.doSave(this.createSaveParams());
	},

	onSave: function () {
		var vm = this.getViewModel(),
			form = this.getView().down('formpanel'),
			saleRegistrationType = vm.get('saleRegistrationType');

		if (!form.validate()) {
			Ext.toast(SDSC.i18n.text.BITTE_PRUFEN_SIE_IHRE_EINGABEN_);
			return;
		}
		var selectedSaleItem = vm.get('selectedSaleItem');
		if (saleRegistrationType === SDSC.EnumMetadata.sale.SaleRegistrationType.constants.NADIN_SALESMAN_CAR.name || saleRegistrationType === SDSC.EnumMetadata.sale.SaleRegistrationType.constants.NADIN_DEALER_CAR.name) {
			(selectedSaleItem)
				? this.getView().getSalesRegistrationConfirmationDialog().show()
				: Ext.toast(SDSC.i18n.text.BITTE_WAHLEN_SIE_EIN_FAHRZEUG_AUS_);
			return;
		}
		this.doSave(this.createSaveParams());
	},

	doSave: function (params) {
		var v = this.getView(),
			me = this,
			vm = this.getViewModel();

		v.mask();

		BC.utils.RequestUtils
			.ajax({
				url: 'salesRegistration/createSaleRegistration.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
					/** @type {SDSC.sales.SaleRegistrationCreationResultOTO} data */
					var data = result.data;
					if (result.success && data) {
						if (data.success) {
							if (data.saleRegistrationRecordPosition) {
								v.fireEvent('salesregistrationcreated', data.saleRegistrationRecordPosition, null, null);
							}
							if (data.saleRegistration) {
								v.showSalesRegistrationRecapitulationDialog(data.saleRegistration);
							} else {
								v.destroy();
							}
						} else if (!Ext.isEmpty(data.messageList)) {
							var msg = me.joinMessages(data.messageList);
							if (data.possibleSkipSaleRegistrationValidation) {
								BC.Msg.confirm(
									BC.i18n.text.common.dlg.confirm.TITLE,
									msg,
									function (choice) {
										if (choice === 'yes') {
											params['skipExternalCarValidation'] = true;
											me.doSave(params);
										}
									});
							} else {
								BC.utils.MessageUtils.showWarning(msg);
							}
						}
					}
				}
			)
			.always(v.unmask, v)
			.done();
	},

	/**
	 * @private
	 * @return {string}
	 */
	joinMessages: function (arr) {
		return (Ext.isArray(arr) && arr.length > 1)
			? arr.join('<br>')
			: arr;
	},

	keyValueRenderer: function (val) {
		return Ext.isObject(val) ? val.text : val;
	},

	/**
	 * @return {object}
	 */
	createSaveParams: function () {
		var r = this.createSaleRegistrationITO(),
			mDataFilter = BC.modelGen.filter.DataFilterITOModel.metadata,
			saleRegistrationListStore = this.getViewModel().getParent().getStore('saleRegistrationListStore');

		r[mDataFilter.gridConfigCode.name] = 'DEFAULT';
		r['skipExternalCarValidation'] = false;

		r[mDataFilter.recordCount.name] = saleRegistrationListStore.getPageSize();
		r[mDataFilter.sort.name] = [];
		saleRegistrationListStore.getSorters().each(function (item) {
			var o = item.serialize();
			r[mDataFilter.sort.name].push({
				name: o.property,
				type: o.direction
			});
		});
		return r;
	},

	/**
	 *
	 * @return {SDSC.sales.SaleRegistrationITO}
	 */
	createSaleRegistrationITO: function () {
		var vm = this.getViewModel(),
			selectedSaleItem = vm.get('selectedSaleItem'),
			saleRegistionType = vm.get('saleRegistrationType'),
			/** @type {SDSC.sales.SaleRegistrationITO} */
			r = {};
		r.commissionNumber = vm.get('commissionNumber').value;
		r.commissionYear = vm.get('commissionYear').value;
		r.saleRegistrationType = saleRegistionType;
		r.salesmanId = vm.get('salesmanId');
		r.vin = vm.get('vin').value;

		if (saleRegistionType === SDSC.EnumMetadata.sale.SaleRegistrationType.constants.NADIN_SALESMAN_CAR.name || saleRegistionType === SDSC.EnumMetadata.sale.SaleRegistrationType.constants.NADIN_DEALER_CAR.name) {
			r.commissionNumber = selectedSaleItem.get('commissionNumber');
			r.commissionYear = selectedSaleItem.get('commissionYear');
		}
		return r;
	},

	/**
	 *
	 * @param {Ext.grid.Grid} grid
	 * @param {SDSC.modelGen.sales.AvailableSaleItemTOModel} record
	 */
	onItemDelete: function (grid, record) {
		if (record.get(SDSC.modelGen.sales.AvailableSaleItemTOModel.metadata.availableSaleDeletionPermissionLevel.name) === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			var me = this;
			BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
				if (choice === 'yes') {
					var vm = me.getViewModel(),
						params = {
							commissionNumber: record.get('commissionNumber'),
							commissionYear: record.get('commissionYear'),
							salesmanId: vm.get('salesmanId')
						};

					BC.utils.RequestUtils
						.ajax({
							url: 'salesRegistration/deleteAvailableSale.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
							tContext: vm.get('tContext')
						})
						.then(function () {
							grid.getStore().remove(record);
						})
						.done();
				}
			});
		}
	}

});
