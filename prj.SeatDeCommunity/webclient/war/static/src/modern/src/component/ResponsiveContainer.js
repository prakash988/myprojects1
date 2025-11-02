/**
 * TODO - add description
 *
 * @author Sreeraj Rajappan
 * @since 15-11-2018
 */
Ext.define('SDSC.component.ResponsiveContainer', {
	extend: 'Ext.Container',
	alias: 'widget.sdscResponsiveContainer',

	mixins: [
		'SDSC.mixin.ResponsiveMixin'
	],

	responsiveFormulas: {
		extra_small: 'width < 576',
		small: 'width >= 576 && width < 768',
		medium: 'width >= 768 && width < 992',
		large: 'width >= 992 && width < 1200',
		extra_large: 'width >= 1200'
	},

	items: [
		/* include child components here */
	]
});