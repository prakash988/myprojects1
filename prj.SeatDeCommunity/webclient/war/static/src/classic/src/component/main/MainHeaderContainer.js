/**
 * Main header container.
 *
 * @author jan.milota
 * @since 12.02.2016
 */
Ext.define('SDSC.component.main.MainHeaderContainer', {
	extend: 'BC.component.main.HeaderContainer',
	alias: 'widget.sdscMainHeaderContainer',

	requires: [
		'BC.component.Button',
		'BC.i18n',
		'SDSC.modelGen.system.SystemInfoOTOModel'
	],

	uses: [
		'BC.component.form.FormPanel',
		'BC.component.form.DisplayField',
		'BC.component.DialogWindow'
	],

	defaults: {
		xtype: 'container',
		defaults: {
			xtype: 'box',
			autoEl: 'div'
		}
	},

	items: [{
		flex: 1,
		height: 30,
		layout: {
			type: 'hbox',
			align: 'stretch'
		},
		items: [{
			itemId: 'headerLogo',
			cls: 'header-logo',
			width: 77,
			height: 25
		}, {
			itemId: 'versionInfoDisplay',
			cls: 'bc-cursor-pointer',
			padding: '1 0 0 5',
			margin: '0 1 1 0',
			flex: 1,
			style: {
				color: '#ccc',
				lineHeight: '30px',
				verticalAlign: 'middle',
				fontSize: '11px',
				clear: 'right',
				borderBottom: '28px solid #585f67',
				borderLeft: '15px solid transparent'
			},
			html: Ext.String.format(
				'{0} ({1})',
				BC.VersionInfo[SDSC.modelGen.system.SystemInfoOTOModel.metadata.applicationVersion.name],
				BC.VersionInfo[SDSC.modelGen.system.SystemInfoOTOModel.metadata.environment.name])
		}, {
			cls: 'logo-flex',
			margin: '1 1 1 0',
			padding: '0 15',
			style: {
				color: '#fff',
				lineHeight: '28px',
				verticalAlign: 'middle',
				fontSize: '14px'
			},
			bind: {
				html: '<b>' + BC.i18n.text.common.tip.user.TEXT + '</b>: {userName}'
			}
		}]
	}, {
		height: 60,
		margin: '0 1',
		layout: {
			type: 'hbox',
			align: 'stretch'
		},
		items: [{
			cls: 'header-banner',
			width: 720
		}, {
			flex: 1,
			cls: 'header-flex'
		}, {
			cls: 'header-text',
			width: 200
		}]
	}],

	initComponent: function () {

		this.callParent(arguments);

		var me = this,
			infoDialog,
			onRender = function (cmp) {
				cmp.getEl().on('click', function () {
					if (!infoDialog) {
						infoDialog = me.createSystemInfoDialog();
					}
					infoDialog.down('bcFormPanel').setValues(BC.VersionInfo);
					infoDialog.show();
				});
			};

		me.down('#versionInfoDisplay').on('render', onRender);
	},

	createSystemInfoDialog: function () {

		var fSystemInfoOTO = SDSC.modelGen.system.SystemInfoOTOModel.metadata,
			dialog = Ext.widget({
				xtype: 'bcDialogWindow',
				modal: true,
				title: 'System info',
				closable: false,
				closeAction: 'hide',
				items: [{
					xtype: 'bcFormPanel',
					defaults: {
						xtype: 'bcDisplayField',
						height: 20
					},
					items: [{
						fieldLabel: 'Version number',
						metadata: fSystemInfoOTO.applicationVersion
					}, {
						fieldLabel: 'Environment',
						metadata: fSystemInfoOTO.environment
					}, {
						fieldLabel: 'Build number',
						metadata: fSystemInfoOTO.buildVersion
					}, {
						fieldLabel: 'Build date',
						metadata: fSystemInfoOTO.buildDate
					}],
					buttons: [
						BC.component.Button.createButtonClose(function () {
							dialog.hide();
						})
					]
				}]
			});

		return dialog
	}
});
