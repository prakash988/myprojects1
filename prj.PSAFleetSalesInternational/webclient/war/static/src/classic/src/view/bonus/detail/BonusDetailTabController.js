/**
 * Bonus Detail Tab Controller
 *
 * @author bretislav.kindl
 * @since 30.07.2021
 */
Ext.define('PSAFS.view.bonus.detail.BonusDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsBonusDetailTabController',

	requires: [
		'BC.component.form.DisplayField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.DateUtils',
		'BC.utils.LinkUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'PSAFS.i18n',
		'PSAFS.modelGen.bonus.BonusDetailOTOModel',
		'PSAFS.view.bonus.detail.BonusMessageUtils'
	],

	onRefresh: function (mode = null) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();
		let params, url,
			tabMode = mode === null ? vm.get('tabMode') : mode;

		if (tabMode === BC.utils.BehaviorUtils.modes.create) {
			url = 'bonus/readBonusDetailForNew.json';
			params = { customerId: vm.get('customerId') };
			vm.set('defaultActiveTab', {
				tabPermissionName: PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusBaseDataPermissionLevel.name,
				viewModel: {
					data: {
						subTabMode: BC.utils.BehaviorUtils.modes.create
					}
				}
			});
		} else {
			url = 'bonus/readBonusDetail.json';
			params = { bonusId: vm.get('bonusId') }
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type{PSAFS.bonus.BonusDetailOTO} data */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('bonusRecord', data);
						me.generateBonusCustomerInfoList(data.bonusCustomerInfoList);
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @param {PSAFS.bonus.BonusCustomerInfoOTO[]} bonusCustomerInfoList
	 */
	generateBonusCustomerInfoList: function (bonusCustomerInfoList) {
		const me = this,
			v = me.getView(),
			infoFieldset = v.lookupReference('bonusCustomerInfoListFieldset');
		infoFieldset.removeAll();
		let newList = [];
		bonusCustomerInfoList.forEach((item) => {
			const customerCareType = Ext.isEmpty(item.customerCareType) ? '' : item.customerCareType.text;
			newList.push({
				xtype: 'container',
				layout: {
					type: 'hbox',
					align: 'stretch'
				},
				scrollable: 'y',
				defaults: {
					xtype: 'bcDisplayField',
					labelWidth: 65,
					flex: 1,
					// minWidth: 120,
				},
				items: [
					{
						padding: '0 0 0 5',
						fieldStyle: 'font-weight: bold;',
						value: item,
						renderer: function (item) {
							if (!Ext.isEmpty(item) && item.viewCustomerPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
								return BC.utils.LinkUtils.generateLink(item.customerLegalName, function () {
									PSAFS.MainTabPanel.openCustomerDetailTab(item.customerId);
								});
							} else {
								return (item) ? item.customerLegalName : '';
							}
						},
					},
					{
						fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.bonusCustomerInfoList.CUSTOMERNATIONALIDENT,
						padding: '0 0 0 5',
						fieldStyle: 'font-weight: bold;',
						value: item.customerNationalIdent,
						renderer: function (item) {
							if (!Ext.isEmpty(item) && item.viewCustomerPermissionLevel === BC.utils.BehaviorUtils.behaviors.ENABLED.name) {
								return BC.utils.LinkUtils.generateLink(item.customerLegalName, function () {
									PSAFS.MainTabPanel.openCustomerDetailTab(item.customerId);
								});
							} else {
								return (item) ? item.customerNationalIdent : '';
							}
						},
					},
					{
						fieldLabel: PSAFS.i18n.text.view.bonus.detail.BonusDetailTab.header.field.bonusCustomerInfoList.CUSTOMERCARETYPE,
						fieldStyle: 'font-weight: bold;',
						value: customerCareType
					}
				]
			})
		});
		if (newList.length > 0) {
			infoFieldset.add(newList);
		}
	},

	onRender: function () {
		this.getView().setLoading(true);
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	/**
	 * @param {PSAFS.view.protocol.detail.baseData.ProtocolDetailBaseDataSubTab} subTab
	 */
	onBonusBaseDataBeforeRender: function (subTab) {
		const vm = this.getViewModel();
		if (vm.get('tabMode') === BC.utils.BehaviorUtils.modes.create) {
			subTab.getViewModel().set('customerId', vm.get('customerId'));
		}
	},

	/**
	 * @param {BC.view.panel.SlaveTab} subTab
	 */
	onSlaveTabDataChanged: function (subTab) {
		const v = this.getView(),
			vm = this.getViewModel(),
			nextSteps = vm.get('createNewSteps');
		if (nextSteps && nextSteps[0] === subTab.bonusModificationStep) {
			if (nextSteps.length > 1) {
				subTab.fireEvent('refresh');
				nextSteps.shift();
				this.manageNextActiveTab(nextSteps);
			}
		}
		v.fireEvent('refresh');

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged'/* dataChangedArgs*/);
		}
	},

	/**
	 * @param {PSAFS.bonus.base.BonusCreationResultOTO} dataChangedArgs
	 */
	onBonusBaseDataChanged: function (dataChangedArgs) {
		const vm = this.getViewModel();
		if (Ext.isObject(dataChangedArgs)) {
			if (dataChangedArgs.bonusId) {
				vm.set('bonusId', dataChangedArgs.bonusId);
			}
			vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
		}
		this.onSlaveTabDataChanged(dataChangedArgs);
	},

	/**
	 * @param {BC.view.panel.SlaveTab} subTab
	 * @param {PSAFS.bonus.base.BonusCreationResultOTO} result
	 */
	onCreateNewBonusResult: function (subTab, result) {
		const vm = this.getViewModel();
		vm.set('bonusId', result.bonusId);
		vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
		vm.set('createNewSteps', result.nextSteps);

		this.getView().fireEvent('datachanged');
		if (!Ext.isEmpty(result.nextSteps)) {
			this.manageNextActiveTab(result.nextSteps);
			subTab.fireEvent('refresh');
		}

		this.getView().fireEvent('refresh');
	},

	/**
	 * It defines subTab.defaultActiveTab according "nextSteps" + defines subTabMode = edit
	 * @param {String[]} nextSteps
	 */
	manageNextActiveTab: function (nextSteps) {
		if (!Ext.isEmpty(nextSteps)) {
			this.getViewModel().set('defaultActiveTab', {
				tabPermissionName: this.bonusModificationStepToPermissionName(nextSteps[0]),
				viewModel: {
					data: {
						activateEditModeOnFirstRefresh: true
						//subTabMode: BC.utils.BehaviorUtils.modes.edit
					}
				}
			});
		}
	},

	bonusModificationStepToPermissionName: function (bonusModificationStep) {
		switch (bonusModificationStep) {
			case PSAFS.EnumMetadata.bonus.base.BonusModificationStep.constants.BONUS_CONFIGURATION_MODIFICATION.name:
				return PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusConfigurationDataPermissionLevel.name;
			case PSAFS.EnumMetadata.bonus.base.BonusModificationStep.constants.BONUS_CUSTOMER_RECIPIENT_MODIFICATION.name:
				return PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusCustomerRecipientDataPermissionLevel.name;
			case PSAFS.EnumMetadata.bonus.base.BonusModificationStep.constants.BONUS_EXCLUSIONS_MODIFICATION.name:
				return PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusExclusionsDataPermissionLevel.name;
			case PSAFS.EnumMetadata.bonus.base.BonusModificationStep.constants.BONUS_PAYMENT_MODIFICATION.name:
				return PSAFS.modelGen.bonus.BonusDetailOTOModel.metadata.viewBonusPaymentDataPermissionLevel.name;
		}
	},

	/**
	 * @param {String} value
	 * @returns {String}
	 * @private
	 */
	validityPeriodRenderer: function (value) {
		/** @type{PSAFS.bonus.BonusDetailOTO} data */
		const bonusRecord = this.getViewModel().get('bonusRecord');

		if (Ext.isEmpty(value) || Ext.isEmpty(bonusRecord) || !bonusRecord.hasOwnProperty('validSince') || !bonusRecord.hasOwnProperty('validUntil')) {
			return "";
		} else {
			return BC.utils.DateUtils.formatDate(bonusRecord.validSince, BC.utils.DateUtils.formats.DATE_ONLY) + ' - ' + BC.utils.DateUtils.formatDate(bonusRecord.validUntil, BC.utils.DateUtils.formats.DATE_ONLY);
		}
	},

	onBonusDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				v.setLoading();
				const params = {
					bonusId: vm.get('bonusId'),
					changeTimestamp: vm.get('bonusRecord.changeTimestamp')
				};
				BC.utils.RequestUtils
					.ajax({
						url: 'bonus/deleteBonus.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
					})
					.then(function (result) {
						if (result.success) {
							/** @type {PSAFS.bonus.base.BonusModificationResultOTO} */
							const data = result.data;
							PSAFS.view.bonus.detail.BonusMessageUtils.showInvalidatedProfitabilityStudyDialog(data.invalidatedProfitabilityStudyList);
							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');
							}
							v.destroy();
						}
					}).always(v.setLoading.bind(v, false))
					.done();
			}
		})
	},

	/**
	 * @param {BC.view.tab.SlaveTabPanel} subTabPanel
	 */
	onSubTabReconfigure: function (subTabPanel) {
		const vm = this.getViewModel(),
			createNewSteps = vm.get('createNewSteps');

		if (!Ext.isEmpty('createNewSteps')) {
			const tabPermissionName = this.bonusModificationStepToPermissionName(createNewSteps[0]),
				subTab = this.getView().down('bcSlaveTabPanel').getSlaveTab(tabPermissionName);

			if (subTab) {
				subTab.fireEvent('aftersetmode', subTab, "edit");
			}
		}


	},

	/**
	 * @param {Ext.tab.Panel} subTabPanel
	 * @param {Ext.Component} newSubTab
	 * @param {Ext.Component} oldCard
	 */
	onSubTabChange: function (subTabPanel, newSubTab, oldCard) {
		if (newSubTab.mode === 'edit') {
			newSubTab.fireEvent('aftersetmode', newSubTab, newSubTab.mode);
		}
	}
});