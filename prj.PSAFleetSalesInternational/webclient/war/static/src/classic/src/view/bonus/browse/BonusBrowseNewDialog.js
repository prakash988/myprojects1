/**
 * Bonus Browse New Dialog
 *
 * @author bretislav.kindl
 * @since 02.08.2021
 */
Ext.define('PSAFS.view.bonus.browse.BonusBrowseNewDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsBonusBrowseNewDialog',

	requires: [
		'BC.component.form.ComboBox',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.view.bonus.browse.BonusBrowseNewDialog.TITLE,

	resetOnShow: true,
	modal: true,
	width: 500,

	form: {
		layout: {
			type: 'hbox',
			align: 'stretch'
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onCreateNewDialog',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelDialog',
				modeBehavior: null
			})
		],

		items: [
			{
				xtype: 'bcComboBox',
				emptyText: PSAFS.i18n.text.view.bonus.browse.BonusBrowseNewDialog.searchComboBox.EMPTY_TEXT,
				fieldLabel: PSAFS.i18n.text.view.bonus.browse.BonusBrowseNewDialog.searchComboBox.FIELD_LABEL,
				defaultBindProperty: 'selection',
				editable: true,
				forceSelection: true,
				hideTrigger: true,
				minChars: 3,
				flex: 1,
				allowBlank: false,
				queryCaching: false,
				queryParam: 'query',
				bind: {
					store: '{clientComboStore}',
					selection: '{selectedClient}'
				}
			}
		]
	}
});