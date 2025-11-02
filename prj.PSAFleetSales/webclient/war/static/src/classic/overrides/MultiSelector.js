/**
 * MultiSelector override to support mandant styling
 *
 * @author adam.dressler
 * @since 15.08.2018
 */
Ext.define('PSAFS.overrides.MultiSelector', {
	override: 'BC.component.multiselector.MultiSelector',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	resizable: false,
	search: {
		resizable: false
	},

	initComponent: function () {
		this.selectToolConfig = this.selectToolConfig || {};
		this.selectToolConfig.cls = 'psafsMultiselectorBtn';

		this.callParent(arguments);

		var search = this.getSearch();
		search.cls = search.cls || '';
		search.cls = this.getMultiSelectorSearchMandantUI() + ' ' + search.cls;

		this.addCls(this.getMultiSelectorMandantUI())
	},

	getMultiSelectorSearchMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('multiSelector-search-', mandantContext);
	},

	getMultiSelectorMandantUI: function () {
		var mandantContext = this.lookupViewModel() ? this.lookupViewModel().get('mandantContext') : BC.userContext;
		mandantContext = mandantContext || BC.userContext;

		return PSAFS.utils.MandantUtils.getMandantUI('multiSelector-', mandantContext);
	}

});