/**
 * Central Account List Dialog Controller
 *
 * @author ilja.meleskevic
 * @since 11/07/2024
 */
Ext.define('PSAFS.view.admin.systemConfiguration.centralAccount.detail.CentralAccountListDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCentralAccountListDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel',
		'PSAFS.modelGen.admin.centralaccount.ChangedCentralAccountITOModel',
		'PSAFS.modelGen.admin.centralaccount.NewCentralAccountITOModel',
	],

	onRefresh: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'centralAccount/readCentralAccountDetailForNew.json'
				: 'centralAccount/readCentralAccountDetail.json',
			params = (this.isCreate(vm))
				? {}
				: { centralAccountId: vm.get('centralAccountId') };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type{PSAFS.admin.centralaccount.CentralAccountDetailOTO} */
				const data = result.data;

				if (result.success === true && data) {
					vm.set('centralAccountListDetail', data);
					vm.getStore('availableProtocolSalesTypeListStore').loadRawData(data.availableProtocolSalesTypeList);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.app.ViewModel} vm
	 * @returns {boolean}
	 */
	isCreate: function (vm) {
		return (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create);
	},

	onEdit: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCancelEdit: function () {
		if (this.getViewModel().get('dialogMode') === BC.utils.BehaviorUtils.modes.edit) {
			this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
			this.onRefresh();
		} else {
			this.getView().destroy();
		}
	},

	onSave: function () {
		const v = this.getView();

		v.setLoading(true);

		if (!v.getForm().isValid()) {
			v.setLoading(false);
			return;
		}

		const vm = this.getViewModel(),
			url = (this.isCreate(vm))
				? 'centralAccount/createCentralAccount.json'
				: 'centralAccount/modifyCentralAccount.json',
			centralAccountListDetail = vm.get('centralAccountListDetail'),
			params = (this.isCreate(vm))
				? BC.utils.RecordUtils.getByTOMetadata(centralAccountListDetail, PSAFS.modelGen.admin.centralaccount.NewCentralAccountITOModel.metadata)
				: BC.utils.RecordUtils.getByTOMetadata(centralAccountListDetail, PSAFS.modelGen.admin.centralaccount.ChangedCentralAccountITOModel.metadata);

		params.protocolSalesTypeList = BC.utils.RecordUtils.idsOf(params.protocolSalesTypeList);

		this.doSave(url, params);
	},

	/**
	 *
	 * @param {String} url
	 * @param {Object} params
	 */
	doSave: function (url, params) {
		const me = this,
			v = this.getView(),
			vm = this.getViewModel();
		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success === true) {
					const data = result.data;

					if (me.isCreate(vm)) {
						vm.set('centralAccountId', data.id);
					}
					v.fireEvent('datachanged', vm.get('centralAccountId'));
					v.destroy();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},


	onDelete: function () {
		const v = this.getView(),
			vm = this.getViewModel();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.confirm.TITLE,
			PSAFS.i18n.text.common.msg.DELETE_ITEM_CONFIRMATION,
			function (button) {
				if (button === 'yes') {
					v.setLoading();
					const params = {
						centralAccountId: vm.get('centralAccountId'),
						changeTimestamp: vm.get('centralAccountListDetail.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'centralAccount/deleteCentralAccount.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params),
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('datachanged');
								v.destroy();
							}
						})
						.always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},


	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onMarketSelect: function (combo, record) {
		const vm = this.getViewModel();

		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			if (record) {
				vm.set('centralAccountListDetail.' + PSAFS.modelGen.admin.centralaccount.CentralAccountDetailOTOModel.metadata.mandant.name, null);
				vm.set('mandantId', null);
				vm.set('marketId', (record) ? record.getId() : null);
				if (vm.get('selectedRrdiMember')) {
					vm.set('selectedRrdiMember', null);
					this.setRrdiMember();
				}
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onMandantSelect: function (combo, record) {
		const vm = this.getViewModel();
		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			vm.set('mandantId', (record) ? record : null);
			if (vm.get('selectedRrdiMember')) {
				vm.set('selectedRrdiMember', null);
				this.setRrdiMember();
			}
		}
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model/Ext.data.Model[]} record
	 */
	onRrdiMemberSelect: function (combo, record) {
		const me = this,
			vm = me.getViewModel();
		if (combo.hasFocus || (combo.picker && combo.picker.hasFocus)) {
			if (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create) {
				me.setRrdiMember(record.getData());
			}
		}
	},

	/**
	 *
	 * @param {PSAFS.admin.centralaccount.CentralAccountRrdiNumberKeyValueOTO} recordData
	 */
	setRrdiMember: function (recordData = null) {
		const vm = this.getViewModel();
		vm.set('centralAccountListDetail.accountName', recordData ? recordData.accountName : null);
		vm.set('centralAccountListDetail.rrdiNumber', recordData ? BC.utils.RecordUtils.idOf(recordData) : null);
		vm.set('centralAccountListDetail.webdacNumber', recordData ? recordData.webdacNumber : null);
	}

});


