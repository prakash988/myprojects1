/**
 * ContactProtocolSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 15-02-2018
 */
Ext.define('PSAFS.view.contact.protocol.ContactProtocolListSubTabController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsContactProtocolListSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactProtocolItemOTOModel'
	],

	onRender: function () {
		var vm = this.getViewModel();

		this.onRefresh(function () {
			// Link to the data invoking all necessary bindings
			vm.linkTo('contactDataLink', '{contactDetailData}');
		});

	},

	onRefresh: function () {
		var vm = this.getViewModel(),
			/**
			 * @type {PSAFS.contact.ContactDetailOTO}
			 */
			contactDetailData = vm.get('contactDetailData');

		BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

			vm.getStore('contactProtocolGridStore').setData(contactDetailData.contactProtocolList);
			vm.notify();

		}, this);
	},

	onNew: function () {
		var me = this,
			vm = me.getViewModel(),
			protocolOTO = PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata,
			gridStore = vm.getStore('contactProtocolGridStore'),
			record = gridStore.getModel().create(),
			selection;

		record.set(protocolOTO.keyword.name, null);
		record.set(protocolOTO.description.name, null);
		record.set(protocolOTO.deadline.name, null);
		record.set(protocolOTO.decision, null);
		record.set(protocolOTO.responsibility, null);

		vm.set('selectedRecord', record);
		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);

		selection = record.getData();
		me.loadDetail(selection, BC.utils.BehaviorUtils.modes.create);

		record.beginEdit();
		gridStore.insert(0, record);
	},

	onDelete: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getContactProtocolDialog(),
			gridStore = vm.getStore('contactProtocolGridStore'),
			selectedRecord = vm.get('selectedRecord');

		Ext.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {
				gridStore.remove(selectedRecord);
				dlg.hide();
			}
		});
	},

	onEdit: function () {
		var me = this,
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.contact.ContactProtocolItemOTO}
			 */
			selection = Ext.isObject(selectedRecord) ? selectedRecord.data : selectedRecord;

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
		me.loadDetail(selection, BC.utils.BehaviorUtils.modes.edit);
	},

	onDetail: function () {
		var me = this,
			vm = me.getViewModel(),
			dlg = me.getView().getContactProtocolDialog(),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.contact.ContactProtocolItemOTO}
			 */
			selection = Ext.isObject(selectedRecord) ? selectedRecord.data : selectedRecord,
			dialogMode = vm.get('contactDetailTabMode') === BC.utils.BehaviorUtils.modes.edit ?
				BC.utils.BehaviorUtils.modes.edit : BC.utils.BehaviorUtils.modes.view;

		vm.set('dialogMode', dialogMode);
		dlg.setLoading(true);

		if (selection) {
			me.loadDetail(selection, dialogMode);
		}
	},

	/**
	 *
	 * @param selection {PSAFS.contact.ContactProtocolItemOTO}
	 * @param mode
	 */
	loadDetail: function (selection, mode) {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			modeLabel = mode === BC.utils.BehaviorUtils.modes.view ? BC.i18n.text.common.btn.details.LABEL :
				mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL : BC.i18n.text.common.btn.neu.LABEL,
			dlg = v.getContactProtocolDialog(),
			form = dlg.getForm();

		dlg.setTitle(PSAFS.i18n.text.contact.protocol.title.PROTOCOL + " - " + modeLabel);
		dlg.show();
		dlg.setLoading(false);

		form.setValues(selection);
		vm.notify();
	},

	onGridRowMove: function (grid, up) {
		var vm = this.getViewModel(),
			store = grid.getStore(),
			record = vm.get('selectedRecord'),
			rIndex = Ext.isEmpty(record) ? null : store.indexOf(record);

		rIndex += up ? -1 : 1;

		if (rIndex < 0 || rIndex > store.getCount()) {
			return;
		}

		store.remove(record);
		store.insert(rIndex, record);
		vm.set('selectedRecord', record);
	},

	onOk: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getContactProtocolDialog(),
			protocolOTO = PSAFS.modelGen.contact.ContactProtocolItemOTOModel.metadata,
			gridStore = vm.getStore('contactProtocolGridStore'),
			form = dlg.getForm(),
			/**
			 * @type {PSAFS.contact.ContactProtocolItemOTO}
			 */
			values = form.getValues(),
			dlgMode = vm.get('dialogMode'),
			record = vm.get('selectedRecord');

		if (dlgMode !== BC.utils.BehaviorUtils.modes.view) {

			record.set(protocolOTO.responsibility.name, values.responsibility);
			record.set(protocolOTO.decision.name, values.decision);
			record.set(protocolOTO.keyword.name, values.keyword);
			record.set(protocolOTO.deadline.name, values.deadline);
			record.set(protocolOTO.description.name, values.description);
			record.set(protocolOTO.contactProtocolId.name, null);

			record.endEdit();
			gridStore.insert(0, record);
		}

		dlg.hide();
	},

	onCloseDialog: function () {
		var me = this,
			vm = this.getViewModel(),
			v = me.getView(),
			record = vm.get('selectedRecord'),
			dialogMode = vm.get('dialogMode'),
			store = vm.getStore('contactProtocolGridStore'),
			dlg = v.getContactProtocolDialog();

		if (dialogMode === BC.utils.BehaviorUtils.modes.create) {

			store.remove(record);
			vm.set('selectedRecord', null);
			record.destroy();

		} else {
			record.cancelEdit();
		}

		dlg.hide();
	}
});