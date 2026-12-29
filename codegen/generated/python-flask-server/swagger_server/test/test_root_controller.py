# coding: utf-8

from __future__ import absolute_import

from flask import json
from six import BytesIO

from swagger_server.test import BaseTestCase


class TestRootController(BaseTestCase):
    """RootController integration test stubs"""

    def test_info(self):
        """Test case for info

        Informations sur l'application et le commit déployé
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/info',
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_info1(self):
        """Test case for info1

        Informations sur l'application et le commit déployé
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/info',
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_root(self):
        """Test case for root

        Point d'entrée de l'API
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}',
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_root1(self):
        """Test case for root1

        Point d'entrée de l'API
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api',
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    import unittest
    unittest.main()
