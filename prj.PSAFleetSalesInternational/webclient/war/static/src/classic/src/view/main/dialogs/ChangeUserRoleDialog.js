/**
 * Change User Role Dialog
 *
 * @author adam.dressler
 * @since 16.01.2018
 */
Ext.define('PSAFS.view.main.dialogs.ChangeUserRoleDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsChangeUserRoleDialog',

	requires: [
		'BC.component.form.ComboBox',
		'BC.data.Store',
		'BC.i18n',
		'BC.utils.RecordUtils',
		'Ext.data.proxy.Memory',
		'Ext.toolbar.Fill',
		'PSAFS.i18n',
		'PSAFS.modelGen.session.UserLoginPossibilityOTOModel',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel'
	],

	height: 150,
	width: 340,
	constrain: true,
	modal: true,
	url: 'login/userLoginPosibility.json',

	title: PSAFS.i18n.text.login.title.USERROLESELECTION,
	form: {
		xtype: 'bcFormPanel',
		markEditableFields: true,

		bbar: [
			'->',
			{
				text: BC.i18n.text.common.btn.ok.LABEL,
				width: 80,
				formBind: true,
				highlight: true,
				handler: function () {
					var m = PSAFS.modelGen.session.UserLoginPossibilityOTOModel.metadata,
						record = this.up('psafsChangeUserRoleDialog').query('combobox')[0].getSelection();


					Ext.Ajax.request({
						url: 'login/changeUserLoginPossibility.json',
						method: 'POST',
						params: {
							marketId: record.get(m.marketId.name),
							mandant: BC.utils.RecordUtils.idOf(record.get(m.mandant.name)),
							dealerId: record.get(m.dealerId.name),
							userRole: BC.utils.RecordUtils.idOf(record.get(m.userRole.name)),
						},
						callback: function () {
							location.reload();
						}
					});
				}
			}, {
				text: BC.i18n.text.common.btn.close.LABEL,
				highlight: true,
				handler: function () {
					this.up('psafsChangeUserRoleDialog').hide();
				}
			}],

		items: [{
			xtype: 'bcComboBox',
			name: 'userLoginPosibilities',
			margin: '10 0',
			width: 314,
			store: Ext.create('BC.data.Store', {
				model: 'PSAFS.modelGen.session.UserLoginPossibilityOTOModel',
				data: BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.availableUserLoginPossibilities.name],
				proxy: 'memory',
				allowBlank: false
			}),
			allowBlank: false,
			editable: false
		}]
	}
});