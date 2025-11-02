/**
 * Payment Term Lead Time Detail Dialog Controller
 *
 * @author bretislav.kindl
 * @since 14.04.2023
 */
Ext.define('PSAFS.view.admin.paymentTermLeadTime.dialog.PaymentTermLeadTimeDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsPaymentTermLeadTimeDetailDialogController',

	requires: [
		'BC.component.form.CheckBox',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.admin.paymentterm.ChangedPaymentTermLeadTimeITOModel',
		'PSAFS.modelGen.admin.paymentterm.NewPaymentTermLeadTimeITOModel',
	],

	onRefresh: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode'),
			url = (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? 'paymentTermLeadTime/readPaymentTermLeadTimeDetailForNew.json'
				: 'paymentTermLeadTime/readPaymentTermLeadTimeDetail.json';

		let params = {};

		if (dialogMode !== BC.utils.BehaviorUtils.modes.create) {
			params.paymentTermLeadTimeId = vm.get('paymentTermLeadTimeId');
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.admin.paymentterm.PaymentTermLeadTimeDetailOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('dialogData', data);
					me.generateRestrictionListContainer(data.restrictionList);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * If the result of communication with server is not success server can send the localized msg and optionally a name of affected field
	 * then PL attempts to find this field and marks it as invalid + assigns the error msg to it
	 * @param {RequestResponse} result
	 */
	manageErrorFromServer: function (result) {
		if (result.affectedFieldName) {
			const field = this.getView().down('[isFormField][name=' + result.affectedFieldName + ']');
			if (field) {
				field.markInvalid(result.msg[0]);
			}
		}
	},


	/**
	 *
	 * @param {PSAFS.admin.paymentterm.PaymentTermLeadTimeRestrictionOTO[]} restrictionList
	 */
	generateRestrictionListContainer: function (restrictionList) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			container = v.lookupReference('restrictionListGroup');

		container.removeAll();

		//saving checkbox prefix to vm
		if (!Ext.isEmpty(restrictionList)) {
			vm.set('checkboxIdPrefix', restrictionList[0].marketId.split(":").slice(0, -1));
		}

		let restrictionListItems = [];
		let i = 0;
		restrictionList.forEach((item) => {
			let newItem = {
				xtype: 'bcCheckBox',
				boxLabel: item.marketName,
				name: 'restrictionListCheckbox-' + item.marketId.split(":").slice(-1),
				checked: item.active,
				disabled: true
			};
			if (BC.utils.BehaviorUtils.isEnabled(item.marketRestrictionFieldPermissionLevel)) {
				Ext.apply(newItem, {
					bind: {
						disabled: '{checkboxDisabled}'
					}
				});
			}
			restrictionListItems.push(newItem);
			i++;
		});
		container.add(restrictionListItems);
		container.setHidden(!restrictionListItems.length);
	},

	onCloseDialog: function () {
		const me = this,
			v = me.getView();
		v.destroy();
	},

	onCancel: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		me.onRefresh();
	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onDelete: function () {
		const me = this;
		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				me.doDelete();
			}
		});
	},

	doDelete: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel();

		let params = {
			paymentTermLeadTimeId: vm.get('dialogData.paymentTermLeadTimeId'),
			changeTimestamp: vm.get('dialogData.changeTimestamp')
		};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'paymentTermLeadTime/deletePaymentTermLeadTime.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
					me.onCloseDialog();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode'),
			url = (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? 'paymentTermLeadTime/createPaymentTermLeadTime.json'
				: 'paymentTermLeadTime/updatePaymentTermLeadTime.json';

		let params = (dialogMode === BC.utils.BehaviorUtils.modes.create)
			? me.createNewPaymentTermLeadTimeITO()
			: me.createChangedPaymentTermLeadTimeITO();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					if (dialogMode === BC.utils.BehaviorUtils.modes.create) {
						const data = result.data;
						vm.set('paymentTermLeadTimeId', data.id);
					}
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					if (v.hasListener('datachanged')) {
						v.fireEvent('datachanged');
					}
					me.onRefresh();
				} else {
					me.manageErrorFromServer(result);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	parseRestrictionList: function (data, idPrefix) {
		let arrayOfIds = [];
		data.forEach((item) => {
			let newNameList = [idPrefix.join(':'), item.getName().split('-').slice(-1)];
			arrayOfIds.push(newNameList.join(':'));
		});
		return arrayOfIds;
	},

	createNewPaymentTermLeadTimeITO: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			data = vm.get('dialogData'),
			restrictionList = v.lookupReference('restrictionListGroup').query('bcCheckBox[value=true]');
		let ito = BC.utils.RecordUtils.getByTOMetadata(data, PSAFS.modelGen.admin.paymentterm.NewPaymentTermLeadTimeITOModel.metadata);
		ito.activeMarketIdList = me.parseRestrictionList(restrictionList, vm.get('checkboxIdPrefix'));
		return ito;
	},

	createChangedPaymentTermLeadTimeITO: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			data = vm.get('dialogData'),
			restrictionList = v.lookupReference('restrictionListGroup').query('bcCheckBox[value=true]');
		let ito = BC.utils.RecordUtils.getByTOMetadata(data, PSAFS.modelGen.admin.paymentterm.ChangedPaymentTermLeadTimeITOModel.metadata);
		ito.activeMarketIdList = me.parseRestrictionList(restrictionList, vm.get('checkboxIdPrefix'));
		return ito;
	}
});