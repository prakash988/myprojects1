/**
 * CustomerPersonCareSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 31-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonCareSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsCustomerPersonCareSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.MessageUtils',
		'PSAFS.i18n'
	],

	onShow: function () {
		var dlg = this.getView();

		dlg.down('bcComboBox').setDisabled(false); //SRA: to fix problem with 'save' button formBind
	},

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO} dialogRecord
			 */
			dialogRecord = vm.get('dialogRecord');

		vm.getStore('responsibleUserGridStore').loadRawData(dialogRecord.responsiblePersonList);
		vm.notify();
	},

	onCreateResponsibleUser: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			userDialog = v.getResponsibleUserDialog(),
			store = vm.getStore('responsibleUserGridStore'),
			storeData = store.data.items,
			excludedIds = [];

		if (Ext.isArray(storeData)) {
			var l = storeData.length;

			for (var i = 0; i < l; i++) {
				if (Ext.isObject(storeData[i])) {
					excludedIds.push(storeData[i].id);
				}
			}
		}

		vm.set('excludedIds', excludedIds);
		userDialog.setTitle(PSAFS.i18n.text.customer.person.field.label.RESPONSIBLE_PERSON + ' - ' + BC.i18n.text.common.btn.neu.LABEL);
		userDialog.getForm().reset();
		userDialog.show();
	},

	onDeleteResponsibleUser: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			store = vm.get('responsibleUserGridStore'),
			record = vm.get('selectedResponsibleUser');

		if (Ext.isEmpty(record)) {
			BC.utils.MessageUtils.showNoRecordSelectedWarning();
			return;
		}

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading(true);
				store.remove(record);
				vm.set('selectedResponsibleUser', null);
			}

			v.setLoading(false);
		});
	},

	onResponsibleUserDialogOk: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			userDialog = v.getResponsibleUserDialog(),
			store = vm.get('responsibleUserGridStore'),
			selectedRecord = vm.get('selectedResponsibleUser');

		store.insert(0, selectedRecord);
		userDialog.down('bcComboBox').setDisabled(true);
		vm.set('selectedResponsibleUser', null);
		userDialog.hide();
	},

	onResponsibleUserDialogCancel: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			userDialog = v.getResponsibleUserDialog();


		userDialog.down('bcComboBox').setDisabled(true);
		vm.set('selectedResponsibleUser', null);
		userDialog.hide();
	}
});