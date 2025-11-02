/**
 * nachricht detail tab
 *
 * @author Jakub Moravec
 * @since 2.7.2020
 */
Ext.define('HDSM.view.admin.nachricht.NachrichtDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmNachrichtDetailTab',

	requires: [
		'BC.component.form.CheckBox',
		'BC.component.form.FormPanel',
		'BC.component.form.TextArea',
		'BC.utils.BehaviorUtils',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'HDSM.modelGen.system.NachrichtOTOModel',
		'HDSM.view.admin.nachricht.NachrichtDetailTabController'
	],

	controller: 'hdsmNachrichtDetailTabController',

	title: HDSM.i18n.text.NACHRICHT,
	cls: 'header-menu-detail',
	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{masterTabMode}'
	},

	bbar: ['->',
		BC.component.Button.createButtonEdit({
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly,
			handler: 'onEdit',
		}),
		BC.component.Button.createButtonSave({ hidden: true, handler: 'onSave' }),
		BC.component.Button.createButtonCancel({ hidden: true, handler: 'onCancel' })
	],

	items: [{
		xtype: 'bcFormPanel',
		bindToRecord: 'nachrichtData',
		layout: 'vbox',
		defaults: {
			labelWidth: 150,
			width: 1000
		},
		items: [
			{
				xtype: 'bcCheckBox',
				fieldLabel: HDSM.i18n.text.NACHRICHT_NACH_DEM_ANMELDEN_ANZEIGEN,
				modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				metadata: HDSM.modelGen.system.NachrichtOTOModel.metadata.istHomeNachricht
			},
			{
				xtype: 'bcTextArea',
				fieldLabel: HDSM.i18n.text.TEXT_DER_NACHRICHT, modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
				metadata: HDSM.modelGen.system.NachrichtOTOModel.metadata.nachrichtText,
				minHeight: 200
			}
		]
	}
	]
});
