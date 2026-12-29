# coding: utf-8

from __future__ import absolute_import

from flask import json
from six import BytesIO

from swagger_server.models.api_error import ApiError  # noqa: E501
from swagger_server.models.evaluation_create_request import EvaluationCreateRequest  # noqa: E501
from swagger_server.models.evaluation_response import EvaluationResponse  # noqa: E501
from swagger_server.test import BaseTestCase


class TestEvaluationsController(BaseTestCase):
    """EvaluationsController integration test stubs"""

    def test_create4(self):
        """Test case for create4

        Créer une évaluation
        """
        body = EvaluationCreateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/evaluations',
            method='POST',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_create5(self):
        """Test case for create5

        Créer une évaluation
        """
        body = EvaluationCreateRequest()
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/evaluations',
            method='POST',
            data=json.dumps(body),
            headers=headers,
            content_type='application/json')
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_delete4(self):
        """Test case for delete4

        Supprimer une évaluation
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/evaluations/{id}'.format(id=789),
            method='DELETE',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_delete5(self):
        """Test case for delete5

        Supprimer une évaluation
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/evaluations/{id}'.format(id=789),
            method='DELETE',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_get4(self):
        """Test case for get4

        Consulter une évaluation
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/evaluations/{id}'.format(id=789),
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_get5(self):
        """Test case for get5

        Consulter une évaluation
        """
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/evaluations/{id}'.format(id=789),
            method='GET',
            headers=headers)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_list4(self):
        """Test case for list4

        Lister / filtrer les évaluations
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('metric', 'metric_example'),
                        ('min_value', 1.2),
                        ('max_value', 1.2),
                        ('dataset_name', 'dataset_name_example')]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/evaluations',
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_list5(self):
        """Test case for list5

        Lister / filtrer les évaluations
        """
        query_string = [('page', 56),
                        ('limit', 10),
                        ('offset', 56),
                        ('sort', 'sort_example'),
                        ('metric', 'metric_example'),
                        ('min_value', 1.2),
                        ('max_value', 1.2),
                        ('dataset_name', 'dataset_name_example')]
        headers = [('x_api_version', 'x_api_version_example'),
                   ('accept_language', 'accept_language_example')]
        response = self.client.open(
            '/api/v{version}/evaluations',
            method='GET',
            headers=headers,
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    import unittest
    unittest.main()
