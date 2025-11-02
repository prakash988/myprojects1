/**
 * Car Model Search Dialog
 *
 * @author petr.darbujan
 * @since 29.12.2022
 */
Ext.define('PSAFS.view.protocol.baseConditionCarModel.dialog.CarModelSearchDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsCarModelSearchDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	uses: [
		'BC.store.KeyValueStore'
	],

	config: {
		/** @cfg {String} */
		url: null,

		/** @cfg {Object} */
		extraParams: null
	},

	width: 500,
	height: 150,
	title: PSAFS.i18n.text.admin.model.dlg.title.CAR_MODEL_NAME,

	closable: false,
	constrain: true,
	modal: true,
	modeHolder: true,
	autoForceMode: true,
	validateOnShow: true,
	resetOnShow: true,

	form: {
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		markEditableFields: true,
		trackResetOnLoad: true,
		bbar: [
			'->',
			PSAFS.component.Button.createButtonNew({
				text: PSAFS.i18n.text.admin.model.btn.text.ADD_MODEL,
				handler: function (button) {
					const dialog = button.up('bcFormDialogWindow');
					dialog.fireEvent('select', dialog.down('bcKeyValueCombo').getValue());
					dialog.hide();
				},
				formBind: true,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			}),
			PSAFS.component.Button.createButtonClose({
				handler: function (button) {
					button.up('bcFormDialogWindow').hide();
				},
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForAll
			})
		],

		defaults: {
			margin: '5 0 0 0',

		},
		items: [
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.admin.model.dlg.title.CAR_MODEL_NAME,//
				emptyText: PSAFS.i18n.text.admin.model.dlg.title.SELECT_CAR_MODEL,
				labelWidth: 140,
				editable: true,
				hideTrigger: true,
				width: 450,
				minChars: 3,
				allowBlank: false,
				enableKeyEvents: true,
				labelStyle: 'padding-top: 2px !important;',
				queryCaching: false,
				queryParam: 'query',
				store: {
					type: 'bcKeyValueStore'
				}
			}
		]
	},

	initComponent: function () {
		this.callParent(arguments);
		const me = this;
		if (this.getUrl()) {
			const proxy = this.down('bcKeyValueCombo').getStore().getProxy();
			proxy.setUrl(this.getUrl());
			const tContext = this.lookupViewModel().get('tContext');
			if (proxy.isContextAware && tContext && !proxy.getTContext()) {
				proxy.setTContext(tContext);
			}
		}
		this.on({
			show: function () {
				this.down('bcKeyValueCombo').focus();
			}
		});
	},

	updateExtraParams: function (newExtraParams) {
		this.down('bcKeyValueCombo').getStore().getProxy().setExtraParams(newExtraParams);
	}
});