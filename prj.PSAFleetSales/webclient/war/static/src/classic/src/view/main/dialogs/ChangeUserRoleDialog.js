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
		'Ext.data.ArrayStore',
		'Ext.toolbar.Fill',
		'PSAFS.model.Mandant',
		'PSAFS.modelGen.session.UserSessionInfoOTOModel'
	],

	height: 150,
	width: 300,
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
					var userOto = PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata,
						userPossibilityIndex = this.up('psafsChangeUserRoleDialog').query('combobox')[0].getValue(),
						selectedUserLoginPossibilities = BC.User[userOto.availableUserLoginPossibilities.name][userPossibilityIndex],
						originalUserId = BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.userId.name];

					Ext.Ajax.request({
						url: 'login/changeUserLoginPossibility.json',
						method: 'POST',
						params: {
							userId: originalUserId,
							mandant: selectedUserLoginPossibilities.mandant.id,
							userRole: selectedUserLoginPossibilities.userRole.id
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
			valueField: 'index',
			displayField: 'name',
			margin: '10 0',
			width: 274,
			store: Ext.create('Ext.data.ArrayStore', {
				model: 'PSAFS.model.Mandant',
				data: function () {
					if (!BC.User) {
						return [];
					}

					var aUserLoginPossibilities = BC.User[PSAFS.modelGen.session.UserSessionInfoOTOModel.metadata.availableUserLoginPossibilities.name],
						convertedUserPossibilities = [];

					if (!aUserLoginPossibilities) {
						return [];
					}

					for (var i = 0; i < aUserLoginPossibilities.length; i++) {

						var userPossibility = aUserLoginPossibilities[i];
						var mandant = userPossibility.mandant;
						var userRole = userPossibility.userRole;

						convertedUserPossibilities.push([i, userRole.text + ' - ' + mandant.text]);
					}
					return convertedUserPossibilities;
				}(),
				allowBlank: false
			}),
			allowBlank: false,
			editable: false
		}]
	}
});