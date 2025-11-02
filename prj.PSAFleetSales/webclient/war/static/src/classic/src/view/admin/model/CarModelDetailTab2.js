/**
 * Car Model Detail
 * @author Vivek.gn
 * @since 09-12-2019
 */
Ext.define('PSAFS.view.admin.model.CarModelDetailTab2', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCarModelDetailTab2',

	requires: [
		'BC.utils.BehaviorUtils',
		'Ext.toolbar.Fill',
		'PSAFS.component.Button',
		'PSAFS.component.carModelBody.CarModelBody',
		'PSAFS.i18n',
		'PSAFS.view.admin.model.CarModelDetailTabController2',
		'PSAFS.view.admin.model.CarModelDetailTabViewModel2'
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

	items: [{
		xtype: 'psafsCarModelBody',
		bind: {
			carModelDetail: '{carModelDetail}',
			mode: '{tabMode}'
		},
		reference: 'carModelBody'
	}],
	bbar: [
		'->',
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
