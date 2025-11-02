/**
 * Bonus Customer Recipient Sub Tab Controller
 *
 * @author solan
 * @since 05-Aug-21
 */
Ext.define('PSAFS.view.bonus.detail.customerRecipient.BonusCustomerRecipientSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsBonusCustomerRecipientSubTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.bonus.customer.ChangedBonusCustomerRecipientDataITOModel',
		'PSAFS.view.bonus.detail.BonusMessageUtils'
	],

	onRefresh: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			params = { bonusId: vm.get('bonusId') };

		view.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/readBonusCustomerRecipientData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.bonus.customer.BonusCustomerRecipientDataOTO} data */
				const data = result.data;

				if (result.success && data) {
					if (vm.get('activateEditModeOnFirstRefresh')){
						vm.set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
						vm.set('activateEditModeOnFirstRefresh', false);
					}
					vm.getStore('customerStore').setData(data.bonusCustomerList);
					vm.getStore('recipientStore').setData(data.bonusProtocolList);
					vm.set('customerRecipientData', data);
					if(!Ext.isEmpty(data.tripartiteSalesInclusionType)){
						vm.set('triPartiteBusinessCheckboxValue', true);
						view.lookupReference('triPartiteBusinessCombo').setValue(data.tripartiteSalesInclusionType);
					}else{
						vm.set('triPartiteBusinessCheckboxValue', false);
						view.lookupReference('triPartiteBusinessCombo').reset();
					}
				}
			}).always(view.setLoading.bind(view, false))
			.done();
	},


	onEdit: function () {
		this.getViewModel().set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		const me = this,
			vm = this.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}, {
				mandantContext: vm.get('mandantContext')
			});
	},

	/**
	 * @returns {PSAFS.bonus.customer.ChangedBonusCustomerRecipientDataITO}
	 */
	createChangedCustomerRecipientDataITO: function () {
		const vm = this.getViewModel(),
			v = this.getView(),
			customerRecipientData = this.getViewModel().get('customerRecipientData'),
			customerStore = vm.getStore('customerStore'),
			recipientStore = vm.getStore('recipientStore'),
			/** @type PSAFS.bonus.customer.ChangedBonusCustomerRecipientDataITO */
			r = BC.utils.RecordUtils.getByTOMetadata(customerRecipientData, PSAFS.modelGen.bonus.customer.ChangedBonusCustomerRecipientDataITOModel.metadata);

		r.bonusId = vm.get('bonusId');
		r.tripartiteSalesInclusionType = v.lookupReference('triPartiteBusinessCombo').getValue();
		r.customerIdList = [];
		r.protocolIdList = [];

		// Take customerIds
		customerStore.each(function (item) {
			const customerId = item.get('customerId');
			r.customerIdList.push(customerId);
		});
		// Take protocolIds
		recipientStore.each(function (item) {
			const protocolId = item.get('protocolId');
			r.protocolIdList.push(protocolId);
		});

		return r;
	},

	onSave: function () {
		const params = this.createChangedCustomerRecipientDataITO();

		this.doSave(params);
	},

	getIdsForSaveFromStore: function (store, propertyName) {
		const result = []
		store.each(function (record) {
			result.push(record.get(propertyName));
		});
		return result;
	},

	/**
	 * @param {PSAFS.bonus.customer.ChangedBonusCustomerRecipientDataITO} params
	 */
	doSave: function (params) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/updateBonusCustomerRecipientData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

				const data = result.data;
				PSAFS.view.bonus.detail.BonusMessageUtils.showInvalidatedProfitabilityStudyDialog(data.invalidatedProfitabilityStudyList);
				const xhrResponse = result.xhrResponse;
				if (xhrResponse && xhrResponse.request && xhrResponse.request.success) {
					const recipientStore = vm.getStore('recipientStore');
					const customerStore = vm.getStore('customerStore');
					const customersIds = me.getIdsForSaveFromStore(customerStore, 'customerId')
					const recipientIds = me.getIdsForSaveFromStore(recipientStore, 'protocolId')
					v.fireEvent('datachanged', v);
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
				}

			}).always(v.setLoading.bind(v, false))
			.done()
	},

	onRemove: function (cmp, vm, record, store, removalPermission, selectedPropertyName) {

		if (removalPermission === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
			BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (choice) {
				if (choice === 'yes') {
					const recipientStore = vm.get('recipientStore'),
						customerId = record.get('customerId');
					let recipientStoreItemsToRemove = [];
					recipientStore.getData().items.forEach((item)=>{
						if(item.get('customerId') === customerId){
							recipientStoreItemsToRemove.push(item);
						}
					});
					recipientStore.remove(recipientStoreItemsToRemove);
					store.remove(record);
					record.destroy();
					vm.set(selectedPropertyName, null);
				}
			});
		} else {
			cmp.setDisabled(true);
		}
	},

	onNewRecipient: function () {
		const vm = this.getViewModel(),
			store = vm.getStore('recipientStore'),
			excludedProtocolIdList = this.getIdsForSaveFromStore(store, 'protocolId'),
			customerIdList = [],
			customerStore = vm.get('customerStore');

		customerStore.getData().items.forEach((item) => {
			customerIdList.push(item.get('customerId'))
		})

		vm.set('excludedProtocolIdList', excludedProtocolIdList);
		vm.set('customerIdList', customerIdList);
		vm.notify();
		this.getView().getBonusRecipientNewDialog().show();
	},

	onRecipientRemove: function (cmp) {
		const vm = this.getViewModel(),
			record = vm.get('selectedRecipient'),
			store = vm.getStore('recipientStore'),
			bonusProtocolRemovalPermissionLevel = record.data.bonusProtocolRemovalPermissionLevel

		this.onRemove(cmp, vm, record, store, bonusProtocolRemovalPermissionLevel, 'selectedRecipient');
	},

	onCreateRecipientNewDialog: function () {
		const view = this.getView(),
			vm = this.getViewModel(),
			recipientStore = vm.getStore('recipientStore'),
			params = {
				bonusId: vm.get('bonusId'),
				protocolId: vm.get('selectedProtocol.id'),
				mandantContext: vm.get('mandantContext')
			};

		vm.set('selectedRecipient', null)
		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/getBonusProtocolItemForNewProtocol.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				const data = result.data;
				if (result.success) {
					if (recipientStore.findExact('protocoolId', result.data.protocolId) === -1) {
						recipientStore.add(data);
					}
				}
			})
			.always(() => {
				view.getBonusRecipientNewDialog().hide();
				view.setLoading(false);
			})
			.done();
	},

	onCancelRecipientDialog: function () {
		this.getView().getBonusRecipientNewDialog().hide();
	},

	onNewCustomer: function () {
		const vm = this.getViewModel(),
			store = vm.getStore('customerStore'),
			excludedCustomerIdList = this.getIdsForSaveFromStore(store, 'customerId');

		vm.set('excludedCustomerIdList', excludedCustomerIdList);
		vm.notify();
		this.getView().getBonusCustomerNewDialog().show();
	},

	onCustomerRemove: function (cmp) {
		const vm = this.getViewModel(),
			record = vm.get('selectedCustomer'),
			store = vm.getStore('customerStore'),
			bonusCustomerRemovalPermissionLevel = record.data.bonusCustomerRemovalPermissionLevel;

		this.onRemove(cmp, vm, record, store, bonusCustomerRemovalPermissionLevel, 'selectedCustomer');
	},


	onCreateNewDialog: function () {
		const view = this.getView(),
			vm = this.getViewModel(),
			customerStore = vm.getStore('customerStore'),
			params = {
				bonusId: vm.get('bonusId'),
				customerId: vm.get('selectedClient').getId()
			};

		vm.set('selectedRecipient', null)
		view.setLoading();
		BC.utils.RequestUtils
			.ajax({
				url: 'bonus/getBonusCustomerItemForNewCustomer.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.bonus.customer.BonusCustomerItemOTO} data
				 */
				const data = result.data;
				if (result.success) {
					customerStore.add(data);
				}
			})
			.always(() => {
				view.getBonusCustomerNewDialog().hide();
				view.setLoading(false);
			})
			.done();
	},

	onCancelDialog: function () {
		this.getView().getBonusCustomerNewDialog().hide();
	},

	onTriPartiteBusinessCheckbox: function (cmp, value){
		const me = this,
			v = me.getView();
		if(cmp.hasFocus && !value){
			v.lookupReference('triPartiteBusinessCombo').reset();
		}
	}
});