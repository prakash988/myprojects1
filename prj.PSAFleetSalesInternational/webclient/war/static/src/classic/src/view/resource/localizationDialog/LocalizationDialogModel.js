/**
 * Localization Dialog Model
 *
 * @author bretislav.kindl
 * @since 05.06.2023
 */
Ext.define('PSAFS.view.resource.localizationDialog.LocalizationDialogModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsLocalizationDialogModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	data: {
		resourceKeyId: null,
		dialogData: null,
		dialogMode: BC.utils.BehaviorUtils.modes.view,
		localeIdPrefix: null
	}
});