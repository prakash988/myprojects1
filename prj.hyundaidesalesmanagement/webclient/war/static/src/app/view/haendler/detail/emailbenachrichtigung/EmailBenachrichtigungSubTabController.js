/**
 * Haendler detail tab controller
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 */
Ext.define('HDSM.view.haendler.detail.emailbenachrichtigung.EmailBenachrichtigungSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.hdsmEmailBenachrichtigungSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'HDSM.modelGen.haendler.HaendlerDetailEmailBenachrichtigungOTOModel',
		'HDSM.utils.Record'
	],

	onRefresh: function () {
		const me = this,
			vm = me.getViewModel(),
			store = vm.getStore('gridStore');
		vm.set('selectedRecord', null);
		if (store) {
			store.reload();
		}
	},

	onEdit: function () {
		const vm = this.getViewModel();
		vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		var me = this;
		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				me.doEditCancel();
			}
		});
	},

	doEditCancel: function () {
		var vm = this.getViewModel();
		vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
		vm.notify();
		this.onRefresh();
	},

	onSave: function () {
		const me = this,
			view = me.getView(),
			vm = me.getViewModel(),
			/** @type {HDSM.haendler.HaendlerDetailEmailBenachrichtigungITO} */
			params = {};
		vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);

		params.idHaendler = vm.get('idHaendler');
		/** @type {HDSM.haendler.HaendlerEmailRegistrationItemITO} */
		params.haendlerEmailRegistrationList = HDSM.utils.Record.getDirtyRecords(vm.getStore("gridStore"), true);

		BC.utils.RequestUtils
			.ajax({
				url: `haendler/modifyHaendlerDetailEmailBenachrichtigung.json`,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {HDSM.haendler.HaendlerDetailEmailBenachrichtigungOTO} */
				const data = result.data;
				if (result.success && data) {
					vm.set('basisdatenData', data);
				}
				view.setLoading(false);

				me.onRefresh();
			})
			.done();
	},

	idEmailRegistration: 0,

	onNewEmailBenachrichtigung: function () {
		let me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getEmailDetailDialog(),
			/** @type {HDSM.haendler.HaendlerEmailRegistrationItemITO} */
			email = {},
			store = vm.get('gridStore'),
			record = store.getModel().create();

		email.idHaendler = vm.get('idHaendler');
		email.email = null;
		email.idEmailRegistration = --me.idEmailRegistration;

		record.set(email);

		vm.getStore('gridStore').insert(0, record);

		vm.set('selectedRecord', record);
		vm.set('editEmailMode', BC.utils.BehaviorUtils.modes.create);

		dlg.show();
	},

	onDeleteEmailBenachrichtigung: function () {
		let vm = this.getViewModel(),
			store = vm.getStore('gridStore'),
			selectedRecord = vm.get('selectedRecord');

		if (selectedRecord) {
			store.remove(selectedRecord);
		}
	},

	onEditEmailBenachrichtigung: function () {
		let me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getEmailDetailDialog();

		vm.set("editEmailMode", BC.utils.BehaviorUtils.modes.edit);

		dlg.show();
	},

	onDialogSave: function (button) {
		let me = this,
			dlg = me.getView().getEmailDetailDialog();

		button.up('bcDialogWindow').hide();

		dlg.hide();
	},

	onDialogCancel: function (button) {
		let me = this,
			vm = me.getViewModel();
		button.up('bcDialogWindow').hide();
		if (vm.get('editEmailMode') === BC.utils.BehaviorUtils.modes.create) {
			vm.get('gridStore').remove(vm.get('selectedRecord'));
			vm.set('selectedRecord', null);
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const metadata = HDSM.modelGen.haendler.HaendlerDetailEmailBenachrichtigungOTOModel.metadata;
		/** @type {HDSM.haendler.HaendlerDetailEmailBenachrichtigungOTO} */
		const d = data.data;
		this.getViewModel().set(metadata.emailBenachrichtigungModificationPermissionLevel.name, d.emailBenachrichtigungModificationPermissionLevel);
	}
});
