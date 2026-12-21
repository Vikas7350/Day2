import unittest

from addition import add, addition


class AdditionTests(unittest.TestCase):
    def test_add_positive_numbers(self):
        self.assertEqual(add(2, 3), 5)

    def test_add_negative_numbers(self):
        self.assertEqual(add(-4, -6), -10)

    def test_add_zero(self):
        self.assertEqual(add(12, 0), 12)

    def test_addition_alias(self):
        self.assertEqual(addition(7, 8), 15)


if __name__ == "__main__":
    unittest.main()
