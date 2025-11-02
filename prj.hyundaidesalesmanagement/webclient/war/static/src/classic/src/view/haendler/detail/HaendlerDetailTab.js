/**
 * Haendler detail tab
 *
 * @author Jakub Moravec
 * @since 10.8.2020
 */
Ext.define('HDSM.view.haendler.detail.HaendlerDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.hdsmHaendlerDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.view.tab.SlaveTabPanel',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'HDSM.i18n',
		'HDSM.modelGen.haendler.HaendlerDetailHeaderOTOModel',
		'HDSM.view.haendler.detail.HaendlerDetailTabController',
		'HDSM.view.haendler.detail.HaendlerDetailTabViewModel'
	],

	uses: [
		'HDSM.view.haendler.detail.basisdaten.BasisdatenSubTab',
		'HDSM.view.haendler.detail.emailbenachrichtigung.EmailBenachrichtigungSubTab'
	],

	controller: 'hdsmHaendlerDetailTabController',
	viewModel: { type: 'hdsmHaendlerDetailTabViewModel' },

	title: HDSM.i18n.text.HANDLER,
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
		title: '{title}'
	},

	items: [{
		xtype: 'bcFormPanel',
		margin: 0,
		padding: 0,
		bindToRecord: 'headerDetailData',
		bodyStyle: 'background: white',
		layout: 'hbox',
		defaults: {
			minWidth: 400
		},
		items: [{
			xtype: 'container',
			layout: 'vbox',
			defaults: {
				labelWidth: 100
			},
			items: [{
				xtype: 'bcDisplayField',
				fieldLabel: HDSM.i18n.text.HANDLER,
				bind: {
					value: '{haendler}',
					tooltip: '{haendler}'
				}
			}, {
				xtype: 'bcDisplayField',
				fieldLabel: HDSM.i18n.text.HANDLERGRUPPE,
				bind: {
					value: '{haendlerGrp}',
					tooltip: '{haendlerGrp}'
				}
			}, {
				xtype: 'bcDisplayField',
				fieldLabel: HDSM.i18n.text.POOLINGGRUPPE,
				hidden: true,
				bind: {
					value: '{hauptPoolingHaendler}',
					tooltip: '{hauptPoolingHaendler}',
					hidden: '{hauptPoolingHdlHidden}'
				}
			}]
		}, {
			xtype: 'container',
			layout: 'vbox',
			defaults: {
				labelWidth: 130
			},
			items: [{
				xtype: 'bcDisplayField',
				fieldLabel: HDSM.i18n.text.DISTRIKT,
				metadata: HDSM.modelGen.haendler.HaendlerDetailHeaderOTOModel.metadata.distrikt
			}, {
				xtype: 'bcDisplayField',
				fieldLabel: HDSM.i18n.text.REGION,
				metadata: HDSM.modelGen.haendler.HaendlerDetailHeaderOTOModel.metadata.region
			}]
		}]
	}, {
		xtype: 'bcSlaveTabPanel',
		modalTabModification: true,
		flex: 1,
		bind: {
			tabPermissions: '{tabPermissions}',
		},
		tabItems: [{
			xtype: 'hdsmBasisdatenSubTab',
			tabPermissionName: 'basisdaten'
		}, {
			xtype: 'hdsmEmailBenachrichtigungSubTab',
			tabPermissionName: 'emailBenachrichtigung'
		}]
	}]
});
