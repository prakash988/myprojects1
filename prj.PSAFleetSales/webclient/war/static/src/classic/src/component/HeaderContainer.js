/**
 * PSAFS Header Container
 * - To have the same style for all headers in the application
 * - Typical usage: main-tab-header
 *
 * @author petr.darbujan
 * @since 30.10.2017
 */
Ext.define('PSAFS.component.HeaderContainer', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsHeaderContainer',

	requires: [
		'PSAFS.utils.MandantUtils'
	],

	cls: 'psafs-header-container ' + PSAFS.utils.MandantUtils.getMandantUI('header-container-', BC.userContext),
	height: 116,
	padding: '8'
});