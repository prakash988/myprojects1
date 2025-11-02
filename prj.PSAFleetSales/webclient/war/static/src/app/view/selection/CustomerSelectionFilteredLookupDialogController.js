/**
 * CustomerSelectionFilteredLookupDialogController
 *
 * @author Sreeraj Rajappan
 * @since 21-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionFilteredLookupDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerSelectionFilteredLookupDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n'
	],

	onDialogShow: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel();

		if (dlg.isRemoval) {
			dlg.setTitle(PSAFS.i18n.text.customer.selection.dlg.title.REMOVECUSTOMERSANDPERSONS);
			vm.set('saveBtnText', PSAFS.i18n.text.customer.selection.btn.label.REMOVEADDRESSES);
		}
		else {
			dlg.setTitle(PSAFS.i18n.text.customer.selection.dlg.title.ADDCUSTOMERSANDPERSONS);
			vm.set('saveBtnText', PSAFS.i18n.text.customer.selection.btn.label.REMOVEADDRESSES);
		}

		if (vm.get('mandantContext') === PSAFS.EnumMetadata.system.Mandant.constants.PEUGEOT.itemCode) {
			vm.set('isPeugeotContext', true);
		}
		else {
			vm.set('isPeugeotContext', false);
		}
	},

	onSaveDialog: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = me.createTestFilterParams(),
			url = dlg.isRemoval ? 'customer/removeCustomerSelectionMembers.json' : 'customer/addCustomerSelectionMembers.json';

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {

					if (result.success) {
						vm.getParent().getView().getController().onRefresh();
						vm.getParent().getStore('gridStore').reload();

						me.resetStores();
						dlg.getForm().reset();
						dlg.hide();
					}
				}
			).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onCloseDialog: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.resetStores();
					dlg.getForm().reset();
					vm.set('filterResult', null);
					dlg.hide();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	resetStores: function () {
		var me = this,
			vm = me.getViewModel();

		vm.getStore('responsiblePersonGridStore').reload();
		vm.getStore('dealerGridStore').reload();
		vm.getStore('selectedAddressTypeStore').reload();
		vm.getStore('selectedInterestTypeStore').reload();
		vm.getStore('selectedBranchesStore').reload();
		vm.getStore('selectedKamStore').reload();
		vm.getStore('zipStore').reload();
	},

	onTestFilterClick: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = me.createTestFilterParams(),
			url = dlg.isRemoval ? 'customer/testRemovingCustomerSelectionMembers.json' : 'customer/testAddingCustomerSelectionMembers.json';

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
					/**
					 * @type {PSAFS.customer.selection.CustomerSelectionFilterStatisticOTO} data
					 */
					var data = result.data;

					if (result.success && data) {
						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

							var customerSelectionType = vm.get('selectedSelectionType'),
								cSelectionTypes = PSAFS.EnumMetadata.customer.selection.CustomerSelectionType.constants,
								textSuffix;

							customerSelectionType = Ext.isObject(customerSelectionType) ? customerSelectionType.id : customerSelectionType;

							switch (customerSelectionType) {
								case cSelectionTypes.CUSTOMER.name :
									textSuffix = PSAFS.i18n.text.customer.selection.text.COMPANIES;
									break;
								case cSelectionTypes.CUSTOMER_PERSON.name :
									textSuffix = PSAFS.i18n.text.common.title.CONTACTPERSON;
									break;
								case cSelectionTypes.CUSTOMER_WITH_ALL_CUSTOMER_PERSONS.name :
									textSuffix = PSAFS.i18n.text.customer.selection.text.CUSTOMERSWITHALLCUSTOMERPERSONS;
									break;
								case cSelectionTypes.CUSTOMER_WITH_MAIN_CUSTOMER_PERSON.name :
									textSuffix = PSAFS.i18n.text.customer.selection.text.CUSTOMERSWITHMAINCONTACTPERSON;
									break;
								default :
									textSuffix = undefined;
							}

							var html1 = Ext.String.format(
								PSAFS.i18n.text.customer.selection.text.FILTERRESULTSUMMARY1,
								data.filteredCount, data.totalCount, textSuffix),
								html2 = (Ext.String.format(
									PSAFS.i18n.text.customer.selection.text.FILTERRESULTSUMMARY2,
									data.alreadySelectedCount, data.newSelectedCount));

							vm.set('filterResult', html1 + '<br/>' + html2);
							vm.notify();
						});
					}
				}
			).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	createTestFilterParams: function () {
		var me = this,
			vm = me.getViewModel(),
			customerSelectionType = vm.get('selectedSelectionType'),
			dealerSelectionType = vm.get('byDealer') ? PSAFS.EnumMetadata.customer.selection.DealerSelectionType.constants.SELECTED_DEALERS.name
				: PSAFS.EnumMetadata.customer.selection.DealerSelectionType.constants.ALL_DEALERS.name,
			dealerStore = vm.getStore('dealerGridStore'),
			addressTypeStore = vm.getStore('selectedAddressTypeStore'),
			interestTypeStore = vm.getStore('selectedInterestTypeStore'),
			customerBranchesStore = vm.getStore('selectedBranchesStore'),
			kamStore = vm.getStore('selectedKamStore'),
			zipStore = vm.getStore('zipStore'),
			responsiblePersonGridStore = vm.getStore('responsiblePersonGridStore'),
			dealerList = me.getAllStoreRecordIds(dealerStore),
			customerTypeList = vm.get('isCustomerTypeChecked') ? me.getAllStoreRecordIds(addressTypeStore) : null,
			customerInterestList = vm.get('isInterestTypeChecked') ? me.getAllStoreRecordIds(interestTypeStore) : null,
			customerBranchList = vm.get('isBranchChecked') ? me.getAllStoreRecordIds(customerBranchesStore) : null,
			responsibleSalesAreaUserList = vm.get('isKamChecked') ? me.getAllStoreRecordIds(kamStore) : null,
			zipList = vm.get('isZipChecked') ? me.getAllStoreRecordIds(zipStore) : null,
			customerPersonResponsibleUserList = vm.get('byResponsiblePerson') ? me.getAllStoreRecordIds(responsiblePersonGridStore) : null,
			/**
			 * @type {PSAFS.customer.selection.CustomerSelectionFilterITO}
			 */
			params = {};

		params.customerSelectionType = Ext.isObject(customerSelectionType) ? customerSelectionType.id : customerSelectionType;
		params.dealerSelectionType = dealerSelectionType;
		params.dealerList = dealerList;
		params.customerTypeList = customerTypeList;
		params.customerInterestList = customerInterestList;
		params.customerBranchList = customerBranchList;
		params.responsibleSalesAreaUserList = responsibleSalesAreaUserList;
		params.isPhoneNotAllowed = vm.get('isPhoneNotAllowed');
		params.isMobileNotAllowed = vm.get('isMobileNotAllowed');
		params.isEmailNotAllowed = vm.get('isEmailNotAllowed');
		params.isPostNotAllowed = vm.get('isPostNotAllowed');
		params.zipList = zipList;
		params.customerPersonResponsibleUserList = customerPersonResponsibleUserList;

		params.customerSelectionId = vm.get('customerSelectionId');
		params['mandantContext'] = vm.get('mandantContext');

		return params;

	},

	onCreateDealerItem: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dealerDlg = v.getDealerSelectionDialog();

		if (vm.get('saveBtnModeBehavior') === BC.utils.BehaviorUtils.modeBehaviors.disabledForAll) {
			vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
		}

		dealerDlg.lookupViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.create);
		dealerDlg.show();
	},

	getAllStoreRecordIds: function (store) {
		var result = [],
			items = store.data.items;

		for (var idx = 0; idx < items.length; idx++) {

			if (store.type === 'bcPrimitiveValueStore') {
				var keyVal = items[idx].getData();
				result.push(keyVal.text);
			}
			else {
				result.push(items[idx].getId());
			}
		}
		return result;
	},

	onDeleteDealerItem: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getDealerSelectionDialog(),
			gridStore = vm.getStore('dealerGridStore'),
			selectedRecord = vm.get('selectedDealer');

		Ext.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				gridStore.remove(selectedRecord);
				if (Ext.isEmpty(gridStore.data.items)) {
					vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
				}
				dlg.hide();
			}
		});
	},

	onSelectSelectionType: function () {
		var me = this,
			vm = me.getViewModel();

		vm.set('filterResult', null);
		me.resetStores();
		me.resetCheckBoxes();
	},

	resetCheckBoxes: function () {
		var me = this,
			vm = me.getViewModel();

		vm.set('byDealer', null);
		vm.set('isCustomerTypeChecked', null);
		vm.set('isInterestTypeChecked', null);
		vm.set('isBranchChecked', null);
		vm.set('isKamChecked', null);
		vm.set('isConsentChecked', null);
		vm.set('isZipChecked', null);
		vm.set('byResponsiblePerson', null);
	},

	onAddressTypeBtnClick: function (c) {
		var me = this,
			vm = me.getViewModel();

		vm.getStore('addressTypeStore').reload();
		me.onShowSearch(c);
	},

	onInterestTypeBtnClick: function (c) {
		var me = this,
			vm = me.getViewModel();

		vm.getStore('interestTypeStore').reload();
		me.onShowSearch(c);
	},

	onBranchBtnClick: function (c) {
		var me = this,
			vm = me.getViewModel();

		vm.getStore('customerBranchesStore').reload();
		me.onShowSearch(c);
	},

	onKamBtnClick: function (c) {
		var me = this,
			vm = me.getViewModel();

		vm.getStore('kamStore').reload();
		me.onShowSearch(c);
	},

	onShowSearch: function (c) {
		c.up('bcMultiSelector').onShowSearch.call(c.up('bcMultiSelector'));
	},

	onZipSelectClick: function () {
		var me = this,
			v = me.getView(),
			zipDlg = v.getZipSelectorDialog();

		zipDlg.show();
	},

	onRemoveZip: function () {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('zipStore'),
			selectedZip = vm.get('selectedZip');

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, PSAFS.i18n.text.news.confirm.msg.DELETENEWS,
			function (choice) {
				if (choice === 'yes') {
					store.remove(selectedZip);
				}
			});
	},

	onSaveZipDialog: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			zipDlg = v.getZipSelectorDialog(),
			params = {},
			mandantContext = vm.get('mandantContext');

		zipDlg.setLoading();

		params.zipCodeEquals = vm.get('zipCodeEquals');
		params.zipCodeBeginsWith = vm.get('zipCodeBeginsWith');
		params.zipCodeStart = vm.get('zipCodeStart');
		params.zipCodeEnd = vm.get('zipCodeEnd');
		params.mandantContext = mandantContext;

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readAvailableZipCodes.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
				context: {
					mandantContext: mandantContext
				}
			})
			.then(function (result) {
					var data = result.data;

					if (result.success && data) {

						BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
							vm.getStore('zipStore').loadRawData(data);
							vm.notify();
						});
					}
					zipDlg.hide();
				}
			).always(zipDlg.setLoading.bind(zipDlg, false))
			.done();
	},

	onCloseZipDialog: function () {
		var me = this,
			v = me.getView(),
			zipDlg = v.getZipSelectorDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					zipDlg.hide();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	onCreateCustomerItem: function () {
		var me = this,
			v = me.getView(),
			dlg = v.getResponsiblePersonDialog();

		dlg.setTitle(PSAFS.i18n.text.customer.person.field.label.RESPONSIBLE_PERSON + ' - ' + BC.i18n.text.common.btn.neu.LABEL);
		dlg.show();
	},

	onDeleteCustomerItem: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.get('responsiblePersonGridStore'),
			record = vm.get('selectedCustomerPerson');

		Ext.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {

				v.setLoading(true);
				store.remove(record);
				vm.set('selectedCustomerPerson', null);
				if(Ext.isEmpty(store.data.items)){
					vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
				}
			}

			v.setLoading(false);
		});
	},

	onResponsiblePersonSelect: function (c, val) {

		this.getViewModel().set('selectedCustomerPerson', val);
	},

	onResponsibleUserDialogOk: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getResponsiblePersonDialog(),
			store = vm.get('responsiblePersonGridStore'),
			selectedRecord = vm.get('selectedCustomerPerson');

		vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.enabledForAll);

		store.insert(0, selectedRecord);
		dlg.hide();
	},

	onResponsibleUserDialogCancel: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getResponsiblePersonDialog();

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					vm.set('selectedCustomerPerson', null);
					vm.set('filterResult', null);
					dlg.hide();
				}
			}, {
				mandantContext: me.getViewModel().get('mandantContext')
			}
		);
	},

	onDealerCheckChange: function (c, newVal) {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('dealerGridStore');

		me.doCheckChangeGridActions(newVal, store);
	},

	onCustomerCheckChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('selectedAddressTypeStore'),
			multiSelector = v.lookupReference('addressTypeMultiSelector');

		me.doCheckChangeActions(multiSelector, newVal, store);
	},

	onInterestCheckChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('selectedInterestTypeStore'),
			multiSelector = v.lookupReference('interestTypeMultiSelector');

		me.doCheckChangeActions(multiSelector, newVal, store);
	},

	onBranchCheckChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('selectedBranchesStore'),
			multiSelector = v.lookupReference('branchesMultiSelector');

		me.doCheckChangeActions(multiSelector, newVal, store);
	},

	onKAMCheckChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.getStore('selectedKamStore'),
			multiSelector = v.lookupReference('kamMultiSelector');

		me.doCheckChangeActions(multiSelector, newVal, store);
	},

	onConsentCheckChange: function (c, newVal) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		if (!newVal) {
			v.lookupReference('isPhoneNotAllowedCombo').reset();
			v.lookupReference('isMobileNotAllowedCombo').reset();
			v.lookupReference('isEmailNotAllowedCombo').reset();
			v.lookupReference('isPostNotAllowedCombo').reset();
		}

		if (Ext.isEmpty(vm.get('isPhoneNotAllowed')) && Ext.isEmpty(vm.get('isMobileNotAllowed')) && Ext.isEmpty(vm.get('isEmailNotAllowed')) && Ext.isEmpty(vm.get('isPostNotAllowed'))) {
			vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
	},

	onZipCheckChange: function (c, newVal) {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('zipStore');

		me.doCheckChangeGridActions(newVal, store);
	},

	onResponsiblePersonCheckChange: function (c, newVal) {
		var me = this,
			vm = me.getViewModel(),
			store = vm.getStore('responsiblePersonGridStore');

		me.doCheckChangeGridActions(newVal, store);
	},

	doCheckChangeActions: function (multiSelector, val, store) {
		if (!val) {
			if (multiSelector && !Ext.isEmpty(store.data.items)) {
				multiSelector.store.removeAll();
			}
			store.data.clear();
			store.removeAll();
			store.sync();
		}

		this.changeSaveBtnState(val, store);
	},

	doCheckChangeGridActions: function (val, store) {
		if (!val) {
			store.removeAll();
			store.sync();
		}

		this.changeSaveBtnState(val, store);
	},

	changeSaveBtnState: function (val, store) {
		var me = this,
			vm = me.getViewModel();

		if(val){
			vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
		else{
			if (Ext.isEmpty(store.data.items) && vm.get('saveBtnModeBehavior') !== BC.utils.BehaviorUtils.modeBehaviors.disabledForAll) {
				vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
			}
			else {
				vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
			}
		}
	},

	onConsentSelect: function () {
		var me = this,
			vm = me.getViewModel();

		if(vm.get('isPhoneNotAllowed') || vm.get('isMobileNotAllowed') || vm.get('isEmailNotAllowed') || vm.get('isPostNotAllowed')){
			vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
		}
		else {
			vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
	},

	onSelectedStoreDatachanged: function (store) {
		var me = this,
			vm = me.getViewModel();

		if(Ext.isEmpty(store.data.items)){
			vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForAll);
		}
		else {
			vm.set('saveBtnModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly);
		}
	}
});