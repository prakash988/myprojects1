/**
 * CustomerContractPortletController
 *
 * @author Sreeraj Rajappan
 * @since 29-03-2018
 */
Ext.define('PSAFS.view.dashboard.CustomerContractPortletController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerContractPortletController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n'
	],

	onRefresh: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params;

		v.setLoading(true);

		params = {
			salesAreaResponsibleUserId: vm.get('salesAreaResponsibleUserId'),
			salesAreaResponsibleUserRole: Ext.isObject(vm.get('salesAreaResponsibleUserRole')) ? vm.get('salesAreaResponsibleUserRole').id : vm.get('salesAreaResponsibleUserRole'),
			useDefault: vm.get('useDefault'),
			mandantContext: BC.User.mandantContext
		};

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/readCustomerContractPortletData.json',
				params: params,
				tContext: vm.get('tContext'),
				context: {
					mandantContext: BC.User.mandantContext
				}
			})
			.then(function (result) {
					/** @type {PSAFS.customer.contract.CustomerContractOverviewOTO} data */
					var data = result.data;
					if (result.success && data) {
						vm.set('salesAreaResponsibleUserRole', data.responsibleUserRole);
						vm.set('salesAreaResponsibleUser', data.salesAreaResponsibleUser);
						vm.set('useDefault', false);
						me.setData(data);

						vm.notify();
					}
				}
			).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {PSAFS.customer.contract.CustomerContractOverviewOTO} data
	 */
	setData: function (data) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			salesAreaResponsibleUserCombo = v.lookupReference('salesAreaResponsibleUserCombo'),
			responsibleUserRoleCombo = v.lookupReference('responsibleUserRoleCombo'),
			customerContractsInProgressItemCmp = v.lookupReference('customerContractsInProgress'),
			currentCustomerContractsInProgressItemCmp = v.lookupReference('currentCustomerContractsInProgress'),
			expiredCustomerContractsItemCmp = v.lookupReference('expiredCustomerContracts'),
			customerContractsExpireIn30DaysItemCmp = v.lookupReference('customerContractsExpireIn30Days'),
			appliedCustomerContractsItemCmp = v.lookupReference('appliedCustomerContracts'),
			releasedCustomerContractsCmp = v.lookupReference('releasedCustomerContracts'),
			activeCustomerContractsCmp = v.lookupReference('activeCustomerContracts');

		if (Ext.isObject(data)) {
			var salesAreaResponsibleUserId = Ext.isObject(data.salesAreaResponsibleUser) ? data.salesAreaResponsibleUser.id : data.salesAreaResponsibleUser,
				salesAreaResponsibleUserRole = Ext.isObject(data.responsibleUserRole) ? data.responsibleUserRole.id : data.responsibleUserRole;

			vm.set('salesAreaResponsibleUserId', salesAreaResponsibleUserId);
			vm.set('salesAreaResponsibleUserRole', salesAreaResponsibleUserRole);
			vm.getStore('userRoleStore').loadRawData(data.availableResponsibleUserRoleList);

			salesAreaResponsibleUserCombo.setValue(data.salesAreaResponsibleUser);
			responsibleUserRoleCombo.setValue(data.responsibleUserRole);

			var customerContractsInProgressHidden;
			if (data.customerContractOverviewForOtherUsersPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {

				vm.set('responsibleUserRoleComboHidden', false);
				salesAreaResponsibleUserRole === null ?
					vm.set('responsibleUserComboHidden', true) :
					vm.set('responsibleUserComboHidden', false);
				customerContractsInProgressHidden = false;

			} else {
				vm.set('responsibleUserRoleComboHidden', true);
				vm.set('responsibleUserComboHidden', true);
				customerContractsInProgressHidden = true;
			}

			var customerContractsInProgressItemsLabel = me.resolveLabel(data.responsibleUserRole);
			me.resolveFixedCustomerOverviewItem(customerContractsInProgressItemCmp, data.customerContractsInProgress, customerContractsInProgressItemsLabel);
			if (customerContractsInProgressHidden) {
				customerContractsInProgressItemCmp.setHidden(true);
			} else {
				customerContractsInProgressItemCmp.setHidden(false);
			}
			me.resolveFixedCustomerOverviewItem(currentCustomerContractsInProgressItemCmp, data.currentCustomerContractsInProgress, PSAFS.i18n.text.customer.contract.dashboard.field.label.CURRENT_CUSTOMER_CONTRACT_IN_PROGRESS);

			/**
			 * @type {PSAFS.customer.contract.CustomerContractOverviewItemOTO} currentCustomerContractsInProgressItem
			 */
			var currentCustomerContractsInProgressItem = data.currentCustomerContractsInProgress;
			if (Ext.isObject(currentCustomerContractsInProgressItem)) {
				if (currentCustomerContractsInProgressItem.viewCustomerContractOverviewItemPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
					vm.set('separatorHidden', false);
				}
			} else {
				vm.set('separatorHidden', true);
			}

			var expiredCustomerContractsItemsLabel = '&bull; ' + PSAFS.i18n.keys.customer.contract.dashboard.field.label.EXPIREDCUSTOMERCONTRACTS.getText(BC.Locale.language, BC.Locale.country, BC.User.mandantContext);
			me.resolveFixedCustomerOverviewItem(expiredCustomerContractsItemCmp, data.expiredCustomerContracts, expiredCustomerContractsItemsLabel);

			var customerContractsExpireIn30DaysItemsLabel = '&bull; ' + PSAFS.i18n.text.customer.contract.dashboard.field.label.CONTRACTSEXPIREIN30DAYS;
			me.resolveFixedCustomerOverviewItem(customerContractsExpireIn30DaysItemCmp, data.customerContractsExpireIn30Days, customerContractsExpireIn30DaysItemsLabel);
			me.resolveFixedCustomerOverviewItem(appliedCustomerContractsItemCmp, data.appliedCustomerContracts, PSAFS.i18n.text.customer.contract.dashboard.field.label.APPLIEDCUSTOMERCONTRACTS);

			/**
			 * @type {PSAFS.customer.contract.CustomerContractOverviewItemOTO} releasedCustomerContractsItem
			 */
			var releasedCustomerContractsItem = data.releasedCustomerContracts;
			me.resolveFixedCustomerOverviewItem(releasedCustomerContractsCmp, releasedCustomerContractsItem, PSAFS.i18n.text.customer.contract.dashboard.field.label.RELEASEDCONTRACTS);

			/**
			 * @type {PSAFS.customer.contract.CustomerContractOverviewItemOTO} activeCustomerContractsItem
			 */
			var activeCustomerContractsItem = data.activeCustomerContracts;
			me.resolveFixedCustomerOverviewItem(activeCustomerContractsCmp, activeCustomerContractsItem, PSAFS.i18n.text.customer.contract.dashboard.field.label.ACTIVECUSTOMERCONTRACTS);
		}
	},

	resolveLabel: function (responsibleUserRole) {
		var me = this,
			vm = me.getViewModel(),
			labelSuffix = null,
			commonPart = PSAFS.i18n.text.customer.contract.dashboard.field.label.CONTRACTSINPROGRESS,
			responsibleUserRoleId = Ext.isObject(responsibleUserRole) ? responsibleUserRole.id : responsibleUserRole;

		if (responsibleUserRoleId === null) {
			var salesAreaResponsibleUserRoleStore = vm.getStore('responsibleUserStore'),
				availableUserRoles = salesAreaResponsibleUserRoleStore.data.items;

			for (var i = 0; i < availableUserRoles.length; i++) {
				var userRole = availableUserRoles[i],
					userRoleName = Ext.isObject(userRole) ? userRole.text : null,
					userRoleId = Ext.isObject(userRole) ? userRole.id : null;

				if (userRoleId === null) {
					continue;
				}

				if (Ext.isEmpty(labelSuffix)) {
					labelSuffix = userRoleName;
				} else {
					labelSuffix += '/' + userRoleName
				}
			}
		} else {
			labelSuffix = Ext.isObject(responsibleUserRole) ? responsibleUserRole.text : responsibleUserRole;
		}

		return Ext.String.format(commonPart, labelSuffix);
	},

	/**
	 *
	 * @param cmp
	 * @param {PSAFS.customer.contract.CustomerContractOverviewItemOTO} customerOverviewItemData
	 * @param label
	 */
	resolveFixedCustomerOverviewItem: function (cmp, customerOverviewItemData, label) {
		var me = this;

		if (Ext.isObject(customerOverviewItemData)) {

			if (customerOverviewItemData.viewCustomerContractOverviewItemPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
				cmp.setHidden(false);
			} else {
				cmp.setHidden(true)
			}
			var result = me.countCodeFormatter(customerOverviewItemData);
			cmp.setValue(result);
		}

		cmp.setFieldLabel(label);
	},

	/**
	 *
	 * @param {PSAFS.customer.contract.CustomerContractOverviewItemOTO} value
	 * @returns {*}
	 */
	countCodeFormatter: function (value) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			val = value.customerContractCount;

		return BC.utils.LinkUtils.generateLink(val, function () {
			PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							salesAreaResponsibleUserRole: vm.get('salesAreaResponsibleUserRole'),
							salesAreaResponsibleUserName: Ext.isObject(vm.get('salesAreaResponsibleUser')) ?
								Ext.isEmpty(vm.get('salesAreaResponsibleUser').id) ? null : vm.get('salesAreaResponsibleUser').text : vm.get('salesAreaResponsibleUser'),
							gridConfig: {
								gridConfigCode: value.customerContractGridViewType
							},
							mandantContext: BC.User.mandantContext
						}
					}
				},
				v.getContractBrowseTabConfig())
			)
		});
	},

	onButtonClick: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel();

		PSAFS.MainTabPanel.openTab(Ext.apply({
				viewModel: {
					data: {
						salesAreaResponsibleUserRole: vm.get('salesAreaResponsibleUserRole'),
						salesAreaResponsibleUserName: Ext.isObject(vm.get('salesAreaResponsibleUser')) ?
							Ext.isEmpty(vm.get('salesAreaResponsibleUser').id) ? null : vm.get('salesAreaResponsibleUser').text : vm.get('salesAreaResponsibleUser'),
						gridConfig: {
							gridConfigCode: PSAFS.EnumMetadata.grid.CustomerContractGridViewType.constants.DEFAULT.name
						},
						mandantContext: BC.User.mandantContext
					}
				}
			},
			v.getContractBrowseTabConfig())
		)
	},

	onResponsibleUserRoleSelect: function (c, selectedRecord) {
		var me = this,
			vm = me.getViewModel(),
			userStore = vm.getStore('responsibleUserStore'),
			salesAreaResponsibleUserRole = vm.get('salesAreaResponsibleUserRole');

		if (salesAreaResponsibleUserRole !== selectedRecord.getId()) {
			vm.set('salesAreaResponsibleUserRole', selectedRecord.getId());
			vm.set('salesAreaResponsibleUserId', null);
			userStore.reload();
			me.onRefresh();
		}
	},

	onSalesAreaResponsibleUserSelect: function (c, selectedRecord) {
		var me = this,
			vm = me.getViewModel(),
			salesAreaResponsibleUserId = vm.get('salesAreaResponsibleUserId');

		if (salesAreaResponsibleUserId !== selectedRecord.getId()) {
			vm.set('salesAreaResponsibleUserId', selectedRecord.getId());
			vm.set('salesAreaResponsibleUser', selectedRecord.getData());
			me.onRefresh();
		}
	}
});