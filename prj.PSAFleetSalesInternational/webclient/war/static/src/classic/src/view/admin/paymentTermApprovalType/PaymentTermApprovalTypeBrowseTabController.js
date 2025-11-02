/**
 * Payment Term Approval Type Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 20.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsPaymentTermApprovalTypeBrowseTabController',

	requires: [
		'BC.component.FormDialogWindow',
		'BC.component.form.KeyValueCombo',
		'BC.component.form.NumberField',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemITOModel',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel',
		'PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeITOModel'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			url = 'paymentTermApproval/readPaymentTermApprovalTypeDetail.json';

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.paymentterm.PaymentTermApprovalTypeDetailOTO} */
				const data = result.data;
				if (result.success === true && data) {
					vm.set('data', data);
					vm.getStore('gridStore').loadRawData(data.authorizationList);
					vm.set('selectedRecord', null);
					me.recalculateDialogStores(data);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	paymentTermApprovalAuthorizationGroupRenderer: function (value) {
		if (Ext.isEmpty(value)) {
			return '';
		}
		return value.text;
	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('tabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.doEditCancel();
				}
			});
	},

	doEditCancel: function () {
		this.getViewModel().set('tabMode', BC.utils.BehaviorUtils.modes.view);
		this.onRefresh();
	},

	onSave: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			url = 'paymentTermApproval/updatePaymentTermApprovalType.json';

		let params = BC.utils.RecordUtils.getByTOMetadata(vm.get('data'), PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeITOModel.metadata);

		let authorizationList = [];
		vm.getStore('gridStore').getData().items.forEach((item) => {
			authorizationList.push(BC.utils.RecordUtils.getByTOMetadata(item.getData(), PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemITOModel.metadata))
		});
		params.authorizationList = authorizationList;
		if (!me.checkAuthorizationListForGaps(authorizationList)) {
			BC.utils.MessageUtils.showWarning(PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.GAP_WARNING_MSG)
			return;
		}

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success === true) {
					me.doEditCancel();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	checkAuthorizationListForGaps: function (authorizationList) {
		let valid = true,
			compVal = 1;
		authorizationList.forEach((item) => {
			let ranking = item[PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel.metadata.ranking.name];
			if (ranking === compVal) {
				compVal++;
			} else if (ranking > compVal) {
				valid = false;
				return false;
			}
		});
		return valid;
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onBtnDelete: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			gridStore = vm.getStore('gridStore'),
			selectedRecord = vm.get('selectedRecord');
		gridStore.remove(selectedRecord);
		vm.set('selectedRecord', null);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onBtnDetail: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('dialogRecord', vm.get('selectedRecord').getData());
		let dlg = v.add(me.detailApprovalDialog());
		dlg.show();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onBtnCreateNew: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('dialogRecord', null);
		let dlg = v.add(me.detailApprovalDialog());
		dlg.show();
	},

	/**
	 *
	 * @param {PSAFS.admin.paymentterm.PaymentTermApprovalTypeDetailOTO} data
	 */
	recalculateDialogStores: function (data) {
		const me = this,
			m = PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel.metadata,
			vm = me.getViewModel();
		let authorizationGroupIdList = [],
			rankingList = [];
		data.authorizationList.forEach((item) => {
			authorizationGroupIdList.push(item[m.paymentTermApprovalAuthorizationGroup.name].id);
			if (Ext.isEmpty(rankingList) || rankingList.at(-1) < item[m.ranking.name]) {
				rankingList.push(item[m.ranking.name]);
			}
		});
		vm.set('excludedPaymentTermApprovalAuthorizationGroupIdList', authorizationGroupIdList);
	},

	detailApprovalDialog: function () {

		return {
			xtype: 'bcFormDialogWindow',
			width: 500,
			title: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.dialog.TITLE,
			modeHolder: true,
			bind: {
				title: '{dialogTitle}',
				mode: '{tabMode}'
			},
			closable: false,
			constrain: true,
			modal: true,
			form: {
				bindToRecord: 'dialogRecord',
				margin: 0,
				padding: 0,
				markEditableFields: true,
				trackResetOnLoad: true,
				fieldDefaults: {
					labelWidth: 200,
				},
				bbar: [
					'->',
					PSAFS.component.Button.createButtonSave({
						handler: 'onSaveDialog',
						formBind: true,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly
					}),
					PSAFS.component.Button.createButtonClose({
						handler: 'onCloseDialog',
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
					})
				],
				layout: {
					type: 'vbox',
					align: 'stretch'
				},
				items: [
					{
						xtype: 'bcNumberField',
						fieldLabel: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.dialog.RANKING,
						metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel.metadata.ranking,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
					},
					{
						xtype: 'bcKeyValueCombo',
						fieldLabel: PSAFS.i18n.text.admin.paymentTermApprovalType.PaymentTermApprovalTypeBrowseTab.dialog.PAYMENTTERMAPPROVALAUTHORIZATIONGROUP,
						metadata: PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel.metadata.paymentTermApprovalAuthorizationGroup,
						modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
						forceSelection: true,
						bind: {
							store: '{paymentTermApprovalAuthorizationGroupStore}',
						},
					}
				]
			}
		}
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onSaveDialog: function (component, e) {
		const me = this,
			vm = me.getViewModel(),
			paymentTermApprovalAuthorizationGroup = component.up('bcFormDialogWindow').down('bcKeyValueCombo'),
			gridStore = vm.getStore('gridStore'),
			dialogRecord = vm.get('dialogRecord');
		let newApproval = BC.utils.RecordUtils.getByTOMetadata(dialogRecord, PSAFS.modelGen.admin.paymentterm.PaymentTermApprovalTypeAuthorizationItemOTOModel.metadata);
		newApproval.paymentTermApprovalAuthorizationGroup = {
			id: paymentTermApprovalAuthorizationGroup.getValue(),
			text: paymentTermApprovalAuthorizationGroup.getRawValue()
		}
		if (dialogRecord.id !== undefined) {
			newApproval.id = dialogRecord.id;
		}
		gridStore.add(newApproval);
		me.onCloseDialog(component, e);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onCloseDialog: function (component, e) {
		component.up('bcFormDialogWindow').destroy();
	}
});