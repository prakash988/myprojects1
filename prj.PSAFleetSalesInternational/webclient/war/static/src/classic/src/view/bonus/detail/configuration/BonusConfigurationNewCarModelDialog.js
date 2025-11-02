/**
 * Bonus Configuration New Car Model
 *
 * @author bretislav.kindl
 * @since 02.08.2021
 */
Ext.define('PSAFS.view.bonus.detail.configuration.BonusConfigurationNewCarModelDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsBonusConfigurationNewCarModelDialog',

	requires: [
		'BC.component.form.ComboBox',
		'Ext.layout.container.HBox',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationNewCarModelDialog.TITLE,

	resetOnShow: true,
	modal: true,
	width: 700,

	form: {
		layout: {
			type: 'hbox',
			align: 'stretch'
		},

		bbar: [
			'->',
			PSAFS.component.Button.createButtonOk({
				handler: 'onCreateNewCarModelDialog',
				formBind: true,
				modeBehavior: null
			}),
			PSAFS.component.Button.createButtonCancel({
				handler: 'onCancelCarModelDialog',
				modeBehavior: null
			})
		],

		items: [
			{
				xtype: 'bcComboBox',
				emptyText: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationNewCarModelDialog.comboBox.EMPTYTEXT,
				fieldLabel: PSAFS.i18n.text.view.bonus.detail.configuration.BonusConfigurationNewCarModelDialog.comboBox.FIELDLABEL,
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
					store: '{carModelComboStore}'
				},
				tpl: Ext.create('Ext.XTemplate',
					'<tpl for=".">',
					'<div class="x-boundlist-item" style="margin:7px 0px;border-bottom:1px solid #f0f0f0;">',
					'<tpl if="bonusProtocolCarModel">',
					'<span style="color:#0fab0f;"> {text}</span>',
					'<tpl else>',
					'{text}',
					'</tpl>',
					'</div>',
					'</tpl>'
				)
			}
		]
	}
});