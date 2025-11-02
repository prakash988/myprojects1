/**
 * Change User Language Dialog
 *
 * @author Vivek.gn
 * @since 22-09-2020
 */
Ext.define('PSAFS.view.main.dialogs.ChangeUserLanguageDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsChangeUserLanguageDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.i18n',
		'Ext.toolbar.Fill',
		'PSAFS.i18n'
	],

	height: 150,
	width: 300,
	constrain: true,
	modal: true,

	title: PSAFS.i18n.text.LANGUAGE_SELECTION,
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
					Ext.Ajax.request({
						url: 'system/changeUserLanguage.json',
						method: 'POST',
						params: {
							languageId: this.lookupViewModel().get('userLanguageSelection').getId()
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
					this.up('psafsChangeUserLanguageDialog').hide();
				}
			}],

		items: [{
			xtype: 'bcKeyValueCombo',
			margin: '10 0',
			width: 274,
			editable: false,
			allowBlank: false,
			bind: {
				store: '{userLanguageStore}',
				selection: '{userLanguageSelection}'
			}
		}]
	}
});
