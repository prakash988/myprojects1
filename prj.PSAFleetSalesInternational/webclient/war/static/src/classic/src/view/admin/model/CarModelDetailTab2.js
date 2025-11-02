/**
 * Car Model Detail
 * @author Vivek.gn
 * @since 09-12-2019
 */
Ext.define('PSAFS.view.admin.model.CarModelDetailTab2', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCarModelDetailTab2',

	requires: [
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.carModelBody.CarModelBody',
		'PSAFS.i18n',
		'PSAFS.view.admin.model.CarModelDetailTabController2',
		'PSAFS.view.admin.model.CarModelDetailTabViewModel2',
		'PSAFS.view.admin.model.CarModelHistoryDialog'
	],

	viewModel: { type: 'psafsCarModelDetailTabViewModel2' },
	controller: 'psafsCarModelDetailTabController2',

	modeHolder: true,
	bind: {
		title: '{tabTitle}',
		mode: '{tabMode}'
	},

	listeners: {
		render: 'onRender'
	},

	layout: 'fit',

	getCarModelDetailTabConfig: function () {
		return { xtype: 'psafsCarModelDetailTab2' };
	},

	lazyItems: [{ xtype: 'psafsCarModelHistoryDialog', lazyConfigName: 'carModelHistoryDialog' }],

	items: [{
		xtype: 'psafsCarModelBody',
		bind: {
			carModelDetail: '{carModelDetail}',
			mode: '{tabMode}'
		},
		listeners: {
			refresh: 'onRefresh'
		},
		reference: 'carModelBody'
	}],
	bbar: [
		'->',
		PSAFS.component.Button.createButtonDetail({
			handler: 'onCarModelHistory',
			iconCls: 'fa fa-history',
			text: PSAFS.i18n.text.SHOW_HISTORY,
			reference: 'psafsHistoryBtn', //for temporary bug fix
			bind: {
				modeBehavior: '{carModelHistoryBtnMB}'
			}
		}),
		PSAFS.component.Button.createButton({
			text: PSAFS.i18n.text.view.admin.model.CarModelDetailTab2.button.text.LCDV_VERSIONS,
			handler: 'onCarModelVersionsList',
			// reference: 'psafsHistoryBtn', //for temporary bug fix
			bind: {
				text: '{carModelVersionBtnText}',
				modeBehavior: '{carModelVersionListBtnMB}'
			}
		}),
		PSAFS.component.Button.createButtonDelete({
			handler: 'onDelete',
			reference: 'psafsDeleteBtn', //for temporary bug fix
			bind: {
				modeBehavior: '{carModelDeletionBtnMB}'
			}
		}),
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			reference: 'psafsEditBtn', //for temporary bug fix
			bind: {
				modeBehavior: '{carModelModificationBtnMB}'
			}
		}),
		PSAFS.component.Button.createButtonCopy({
			handler: 'onCopyCarModel',
			text: PSAFS.i18n.text.admin.model.detail.btn.text.COPY,
			bind: {
				modeBehavior: '{carModelCopyBtnMB}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onCancel'
		})
	]
});