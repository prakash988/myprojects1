/**
 * Protocol Base Condition Detail Tab Controller
 *
 * @author Vivek.gn
 * @since 14-10-2020
 */
Ext.define('PSAFS.view.protocol.condition.ProtocolBaseConditionSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolBaseConditionSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.DateUtils',
		'BC.utils.RecordUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.modelGen.protocol.condition.ChangedProtocolBaseConditionBaseDataITOModel',
		'PSAFS.modelGen.protocol.condition.NewProtocolBaseConditionITOModel',
		'PSAFS.view.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog'
	],

	uses: [
		'BC.utils.MessageUtils'
	],

	/**
	 * @private
	 */
	refreshPending: false,

	onRender: function () {
		this.onRefresh();
	},

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			url = (vm.get('baseConditionTabMode') === BC.utils.BehaviorUtils.modes.create)
				? 'protocolBaseCondition/readProtocolBaseConditionBaseDataForNew.json'
				: 'protocolBaseCondition/readProtocolBaseConditionBaseData.json';

		let params = { protocolBaseConditionId: vm.get('protocolBaseConditionId') };

		if (vm.get('baseConditionTabMode') === BC.utils.BehaviorUtils.modes.create) {
			params.protocolBaseConditionSplitType = vm.get('splitBaseCondition.id');
		}

		this.refreshPending = true;
		BC.utils.RequestUtils.ajax({
			url: url,
			params: BC.utils.RequestUtils.encodeRequestParams(params)
		})
			.then(function (result) {
				/** @param {PSAFS.protocol.condition.ProtocolBaseConditionBaseDataOTO} data */
				const data = result.data;

				if (result.success) {
					me.fixDateFields(data);
					vm.set('protocolBaseConditionBaseData', data);
					vm.set('protocolBehaviorInfo', data.protocolBehaviorInfo);
					vm.set('protocolBaseConditionBaseDataModificationPermissionLevel', data.protocolBaseConditionBaseDataModificationPermissionLevel)
					vm.set('promoCodesFieldPermissionLevel', data.promoCodesFieldPermissionLevel);
					vm.set('marketFieldPermissionLevel', data.marketFieldPermissionLevel);
					vm.set('mandantFieldPermissionLevel', data.mandantFieldPermissionLevel);
					vm.set('protocolTypeFieldPermissionLevel', data.protocolTypeFieldPermissionLevel);
					vm.set('carModelSetFieldPermissionLevel', data.carModelSetFieldPermissionLevel);
					vm.set('marketId', data.market ? data.market.id : null);
					vm.set('mandantId', data.mandant ? data.mandant.id : null);
					vm.set('protocolLevel', data.protocolLevel ? data.protocolLevel.text : null);
					vm.set('salesType', data.protocolSalesType ? data.protocolSalesType.text : null);
					vm.set('protocolBuybackType', data.buybackType ? data.buybackType.text : null);
					vm.getStore('acceptedPromoCodeStore').loadData(data.availablePromoCodeList);
					vm.getStore('promoCodeMultiselectorStore').loadData(data.promoCodeList);
					vm.getStore('defaultPromoCodeStore').loadData(data.defaultPromoCodeList);
					vm.getStore('leaserListStore').loadData(data.protocolBaseConditionLeaserList);
					vm.getStore('tcoCodeStore').loadRawData(data.tcoCodeList);
					v.lookupReference('tcoCodeListTagField').getTagField().setValue(data.tcoCodeList);
					vm.getStore('cashCcbCodeStore').loadRawData(data.cashCcbCodeList);
					v.lookupReference('cashCcbCodeList').getTagField().setValue(data.cashCcbCodeList);
					vm.getStore('leaserCcbCodeStore').loadRawData(data.leaserCcbCodeList);
					v.lookupReference('leaserCcbCodeList').getTagField().setValue(data.leaserCcbCodeList);
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},

	/**
	 * @private
	 * @param {PSAFS.protocol.condition.ProtocolBaseConditionBaseDataOTO} data
	 */
	fixDateFields: function (data) {
		try {
			if (Ext.isString(data.validSince)) {
				data.validSince = Ext.Date.parse(data.validSince, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.minimalValidSince)) {
				data.minimalValidSince = Ext.Date.parse(data.minimalValidSince, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.maximalValidSince)) {
				data.maximalValidSince = Ext.Date.parse(data.maximalValidSince, BC.utils.DateUtils.formats.SERVER)
			}

			if (Ext.isString(data.validUntil)) {
				data.validUntil = Ext.Date.parse(data.validUntil, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.minimalValidUntil)) {
				data.minimalValidUntil = Ext.Date.parse(data.minimalValidUntil, BC.utils.DateUtils.formats.SERVER)
			}
			if (Ext.isString(data.maximalValidUntil)) {
				data.maximalValidUntil = Ext.Date.parse(data.maximalValidUntil, BC.utils.DateUtils.formats.SERVER)
			}

		} catch (error) {
		}
	},

	onBaseConditionSave: function () {
		const me = this,
			vm = me.getViewModel(),
			mode = vm.get('baseConditionTabMode'),
			form = me.getView().down('bcFormPanel');

		//validation
		form.validate();
		if (!form.isValid()) {
			return;
		}

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			me.createNewBaseCondition();
		} else {
			me.modifyBaseCondition();
		}
	},

	modifyBaseCondition: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = me.getBaseConditionItoMetadata(PSAFS.modelGen.protocol.condition.ChangedProtocolBaseConditionBaseDataITOModel.metadata);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/modifyProtocolBaseCondition.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					vm.set('baseConditionTabMode', BC.utils.BehaviorUtils.modes.view);
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');  // to refresh browse tab
					}
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * Get BaseCondition Ito Metadata object
	 * @return {PSAFS.protocol.condition.NewProtocolBaseConditionITO | PSAFS.protocol.condition.ChangedProtocolBaseConditionBaseDataITO}
	 */
	getBaseConditionItoMetadata: function (metadata) {
		const me = this,
			vm = me.getViewModel(),
			protocolBaseConditionBaseData = vm.get('protocolBaseConditionBaseData'),
			/** @type {PSAFS.protocol.condition.NewProtocolBaseConditionITO | PSAFS.protocol.condition.ChangedProtocolBaseConditionBaseDataITO} */
			params = BC.utils.RecordUtils.getByTOMetadata(protocolBaseConditionBaseData, metadata);

		params.defaultPromoCodeList = [];
		params.availablePromoCodeList = [];

		let promoCodeMultiselectorStore = vm.getStore('promoCodeMultiselectorStore');

		promoCodeMultiselectorStore = (promoCodeMultiselectorStore.getData().getSource() || promoCodeMultiselectorStore.getData()).getRange();

		for (let i = 0; i < promoCodeMultiselectorStore.length; i++) {
			if (promoCodeMultiselectorStore[i].getData().isDefault === true) {
				params.defaultPromoCodeList.push(promoCodeMultiselectorStore[i].getData().id);
			} else {
				params.availablePromoCodeList.push(promoCodeMultiselectorStore[i].getData().id)
			}
		}

		const protocolBaseConditionId = vm.get('protocolBaseConditionId');
		if (protocolBaseConditionId) {
			(vm.get('baseConditionTabMode') === BC.utils.BehaviorUtils.modes.create)
				? params.sourceProtocolBaseConditionId = protocolBaseConditionId    //protocolBaseCondition - split
				: params.protocolBaseConditionId = protocolBaseConditionId;
		}

		params.tcoCodeList = BC.utils.RecordUtils.idsOf(params.tcoCodeList);
		params.cashCcbCodeList = BC.utils.RecordUtils.idsOf(params.cashCcbCodeList);
		if (params.ccbUsageType === PSAFS.EnumMetadata.protocol.ProtocolBaseConditionCcbUsageType.constants.SEPARATED.name) {
			params.leaserCcbCodeList = BC.utils.RecordUtils.idsOf(params.leaserCcbCodeList);
		} else {
			params.leaserCcbCodeList = [];
		}

		if (params.sourceProtocolBaseConditionId) {
			params.protocolBaseConditionSplitType = vm.get('splitBaseCondition.id');
		}

		params.protocolBaseConditionLeaserIdList =  BC.utils.RecordUtils.idsOf(vm.getStore('leaserListStore').data.items);

		return params;
	},

	createNewBaseCondition: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = me.getBaseConditionItoMetadata(PSAFS.modelGen.protocol.condition.NewProtocolBaseConditionITOModel.metadata);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/createProtocolBaseCondition.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					vm.set('protocolBaseConditionId', result.data.id);
					vm.set('baseConditionTabMode', BC.utils.BehaviorUtils.modes.view);
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');  // to refresh browse tab
					}
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onBaseConditionEditClick: function () {
		this.getViewModel().set('baseConditionTabMode', BC.utils.BehaviorUtils.modes.edit)
	},

	onPromoCodeButtonClick: function (c) {
		const me = this,
			vm = me.getViewModel();

		vm.getStore('promoCodeSearchStore').reload();
		me.onShowSearch(c);
	},

	onShowSearch: function (c) {
		c.up('bcMultiSelector').onShowSearch.call(c.up('bcMultiSelector'));
	},

	onMarketSelect: function (combo) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('baseConditionTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
				vm.set('protocolBaseConditionBaseData.mandant', null);
				vm.set('protocolBaseConditionBaseData.protocolType', null);
				vm.set('protocolBaseConditionBaseData.promoCodeList', null);
				vm.set('protocolBaseConditionBaseData.carModelSet', null);
				vm.set('protocolTypeSelection', null);
				me.lookupReference("baseConditionModelSetCombo").setValue(null);
				me.lookupReference("validSinceField").setValue(null);
				me.lookupReference("validUntilField").setValue(null);
				if (vm.get('promoCodeMultiselectorStore')) {
					vm.get('promoCodeMultiselectorStore').removeAll();
				}
			}
		}
	},

	onMandantSelect: function (combo) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('baseConditionTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
				vm.set('protocolBaseConditionBaseData.protocolType', null);
				vm.set('protocolBaseConditionBaseData.promoCodeList', null);
				vm.set('protocolBaseConditionBaseData.carModelSet', null);
				vm.set('protocolTypeSelection', null);
				me.lookupReference("baseConditionModelSetCombo").setValue(null);
				if (vm.get('promoCodeMultiselectorStore')) {
					vm.get('promoCodeMultiselectorStore').removeAll();
				}
			}
		}
	},

	/**
	 * @param {Ext.form.field.Date} field
	 * @param {Date} newValue
	 */
	onValidSinceChange: function (field, newValue) {
		if (this.getViewModel().get('baseConditionTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if ((field.hasFocus || (field.picker && field.picker.hasFocus)) && field.isValid() && this.lookupReference('validUntilField').isValid()) {
				this.getViewModel().set('protocolBaseConditionBaseData.' + PSAFS.modelGen.protocol.condition.NewProtocolBaseConditionITOModel.metadata.validSince.name, newValue);
				this.onChangeValidateCondition();
			}
		}
	},

	/**
	 * @param {Ext.form.field.Date} field
	 * @param {Date} newValue
	 */
	onValidUntilChange: function (field, newValue) {
		if (this.getViewModel().get('baseConditionTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if ((field.hasFocus || (field.picker && field.picker.hasFocus)) && field.isValid() && this.lookupReference('validSinceField').isValid()) {
				this.getViewModel().set('protocolBaseConditionBaseData.' + PSAFS.modelGen.protocol.condition.NewProtocolBaseConditionITOModel.metadata.validUntil.name, newValue);
				this.onChangeValidateCondition();
			}
		}
	},

	onCCBFocusLeave: function (field){
		if (this.getViewModel().get('baseConditionTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			this.onChangeValidateCondition();
		}
	},

	/**
	 * @param {boolean} editProtocolType
	 */
	onChangeValidateCondition: function (editProtocolType = true) {

		if (!this.lookupReference('validSinceField').isValid() || !this.lookupReference('validUntilField').isValid()) {
			return;
		}

		const v = this.getView(),
			vm = this.getViewModel(),
			params = this.getBaseConditionItoMetadata(PSAFS.modelGen.protocol.condition.NewProtocolBaseConditionITOModel.metadata),
			carModelSetField = this.lookupReference("baseConditionModelSetCombo");

		if (!params.marketId || !params.mandantId) {
			return;
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/validateProtocolBaseCondition.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					/**
					 *  @type {PSAFS.protocol.condition.ProtocolBaseConditionValidationResultOTO} data
					 */
					const data = result.data;

					if (data.message) {
						BC.utils.MessageUtils.showMsgBox({
							type: BC.utils.MessageUtils.types.WARNING,
							title: BC.i18n.text.common.dlg.confirm.TITLE,
							msg: data.message
						});
					}

					if (editProtocolType) {
						vm.set('protocolTypeSelection', data.protocolType);
					}
					carModelSetField.setValue(data.carModelSet);
					let multiSelectorList = data.availablePromoCodeList;
					data.defaultPromoCodeList.forEach(function (item) {
						item.isDefault = true;
						multiSelectorList.push(item);
					});
					vm.set('protocolBaseConditionBaseData.tcoUsageType', data.tcoUsageType);
					vm.set('protocolBaseConditionBaseData.tcoCodeList', data.tcoCodeList);
					vm.set('protocolBaseConditionBaseData.tcoFieldPermissionLevel', data.tcoFieldPermissionLevel);
					vm.getStore('tcoCodeStore').loadRawData(data.tcoCodeList);
					v.lookupReference('tcoCodeListTagField').getTagField().setValue(data.tcoCodeList);
					vm.getStore('cashCcbCodeStore').loadRawData(data.cashCcbCodeList);
					v.lookupReference('cashCcbCodeList').getTagField().setValue(data.cashCcbCodeList);
					vm.getStore('leaserCcbCodeStore').loadRawData(data.leaserCcbCodeList);
					v.lookupReference('leaserCcbCodeList').getTagField().setValue(data.leaserCcbCodeList);
					vm.set('protocolBaseConditionBaseData.ccbUsageType', data.ccbUsageType);
					vm.set('protocolBaseConditionBaseData.ccbFieldPermissionLevel', data.ccbFieldPermissionLevel);
					vm.set('protocolBaseConditionBaseData.cashCcbCodeList', data.cashCcbCodeList);
					vm.set('protocolBaseConditionBaseData.leaserCcbCodeList', data.leaserCcbCodeList);
					vm.getStore('promoCodeMultiselectorStore').setData(multiSelectorList);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onProtocolTypeChange: function (combo, record) {

		const vm = this.getViewModel(),
			me = this;

		if (vm.get('baseConditionTabMode') !== BC.utils.BehaviorUtils.modes.view && !this.refreshPending) {
			if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {

				if (record === null) {
					vm.set('protocolBuybackType', null);
					vm.set('protocolLevel', null);
					vm.set('salesType', null);
				} else {
					vm.set('protocolBuybackType', record.get('protocolBuybackType').text);
					vm.set('protocolLevel', record.get('protocolLevel').text);
					vm.set('salesType', record.get('protocolSalesType').text);
				}

				me.onChangeValidateCondition(false);

				this.reloadBehaviorInfo(record.get('id'));
			}
		}
	},

	reloadBehaviorInfo: function (protocolTypeId) {
		const v = this.getView(),
			vm = this.getViewModel(),
			params = {
				protocolTypeId: protocolTypeId
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/readProtocolBehaviorInfo.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					vm.set('protocolBaseConditionBaseData.protocolBehaviorInfo', result.data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onProtocolCarModelSetTypeChange: function (btn, newValue) {
		const form = btn.up('psafsProtocolBaseConditionSubTab').down('bcFormPanel'),
			checkboxGroup = btn.up('fieldset').getComponent('checkboxGroupContainer');
		checkboxGroup.allowBlank = !newValue;
		form.validate();
	},

	onProtocolTypeStoreLoad: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			baseConditionProtocolTypeStore = vm.getStore('baseConditionProtocolType'),
			protocolType = vm.get('protocolBaseConditionBaseData').protocolType;

		if (Ext.isEmpty(baseConditionProtocolTypeStore.findRecord('id', protocolType))) {
			v.lookupReference('baseConditionProtocolTypeCombo').clearValue();
		}
	},

	onCarModelStoreLoad: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			baseConditionCarModelSetTypeStore = vm.getStore('baseConditionCarModelSetType'),
			carModelSet = vm.get('protocolBaseConditionBaseData').carModelSet;

		if (Ext.isEmpty(baseConditionCarModelSetTypeStore.findRecord('id', carModelSet))) {
			v.lookupReference('baseConditionModelSetCombo').clearValue();
		}
	},

	onBaseConditionCancelClick: function () {
		const me = this;

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				me.doEditCancel();
			}
		});
	},

	doEditCancel: function () {
		const me = this,
			vm = me.getViewModel();

		if (vm.isCreateMode()) {
			this.onClose();
			return;
		}

		vm.set('baseConditionTabMode', BC.utils.BehaviorUtils.modes.view);
		vm.notify();
		this.onRefresh();
	},

	onSplitBaseConditionDialogClose: function (btn) {
		let me = this,
			dlg = btn.up('bcFormDialogWindow');
		dlg.hide();
		dlg.destroy();
	},

	onSplitBaseConditionDialogOk: function (btn) {
		const me = this,
			vm = me.getViewModel();
		me.onSplitBaseConditionDialogClose(btn);
		vm.set('baseConditionTabMode', BC.utils.BehaviorUtils.modes.create);
		me.onRefresh();
	},

	onNewBaseConditionClick: function () {
		const me = this,
			v = me.getView();

		let dlg = v.add({ xtype: 'psafsProtocolBaseConditionSplitFormDialog' });
		dlg.show();
	},

	onBaseConditionDownloadClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/getProtocolBaseConditionDataExport.json',
				params: { protocolBaseConditionId: vm.get('protocolBaseConditionId') }
			})
			.then(function (result) {
					const data = result.data;
					if (result.success && data) {
						BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", { "docId": data.id }, true);
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.data.Store} store
	 */
	onCarModelSetBeforeLoad: function (store) {
		const extraParams = store.getProxy().getExtraParams();
		return !(!Ext.isDate(extraParams.validSince) || !Ext.isDate(extraParams.validUntil));

	},

	onNewLeaser: function () {
		const vm = this.getViewModel(),
			store = vm.getStore('leaserListStore');
		let	excludedCustomerIdList = BC.utils.RecordUtils.idsOf(store.data.items);

		if (!excludedCustomerIdList.length){
			excludedCustomerIdList = null;
		}

		vm.set('excludedCustomerIdList', excludedCustomerIdList);
		vm.notify();
		this.getView().getProtocolBaseConditionAddLeaserDialog().show();
	},

	onLeaserRemove: function (cmp) {
		const vm = this.getViewModel(),
			record = vm.get('selectedLeaser'),
			store = vm.getStore('leaserListStore');
		store.remove(record);
	},


});