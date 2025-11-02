/**
 * This class has originated as a helper for the localization process. The `define` in here solves require issues for the various lang bundles.
 * First, the namespace of `i18n` gets stored into a local variable. The `define` overrides this namespace. Then the namespace gets restored.
 * Make sure you include all requested locale bundles in the `require` directive, starting with the `default` one!
 *
 * @author jan.milota
 * @since 21.09.2015
 */

var i18n = SDSC.i18n;

//noinspection MismatchedClassNameInspection,RequiresInspection
Ext.define('SDSC.i18n', {

	// The order is VERY important!
	// - Always make sure all generated files are required before any app components.
	// - The default localization bundle has to be required before any of those more specific.
	requires: [
		'SDSC.lang.default',
		'SDSC.lang.de',
		'SDSC.lang.de_DE_N',
		'SDSC.lang.de_DE_A',
		'BC.i18n.Localizator'
	]
});

SDSC.i18n = i18n || {};

// LOCALIZATION SETUP
// It needs to be done after Ext is loaded but before components are processed.
BC.i18n.Localizator.addRootContext(SDSC.i18n);
// BC.Locale is rendered into the .jsp
//noinspection JSUnresolvedVariable, JSUnresolvedFunction
BC.i18n.Localizator.setLocale(BC.Locale);